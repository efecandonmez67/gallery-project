package com.efecandonmez.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.Optional;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.efecandonmez.dto.CurrencyRatesResponse;
import com.efecandonmez.dto.DtoCar;
import com.efecandonmez.dto.DtoCustomer;
import com.efecandonmez.dto.DtoGallerist;
import com.efecandonmez.dto.DtoSaledCar;
import com.efecandonmez.dto.DtoSaledCarIU;
import com.efecandonmez.enums.CarStatusType;
import com.efecandonmez.enums.CurrencyType;
import com.efecandonmez.exception.BaseException;
import com.efecandonmez.exception.ErrorMessage;
import com.efecandonmez.exception.MessageType;
import com.efecandonmez.model.Car;
import com.efecandonmez.model.Customer;
import com.efecandonmez.model.SaledCar;
import com.efecandonmez.repository.CarRepository;
import com.efecandonmez.repository.CustomerRepository;
import com.efecandonmez.repository.GalleristRepository;
import com.efecandonmez.repository.SaledCarRepository;
import com.efecandonmez.service.ICurrencyRatesService;
import com.efecandonmez.service.ISaledCarService;
import com.efecandonmez.utils.DateUtils;

@Service
public class SaledCarServiceImpl implements ISaledCarService{

    private final CustomerRepository customerRepository;
	
	@Autowired
	private CarRepository carRepository;
	
	@Autowired
	private GalleristRepository galleristRepository;
	
	@Autowired
	private ICurrencyRatesService currencyRatesService;
	
	@Autowired
	private SaledCarRepository saledCarRepository;
	
	public BigDecimal convertCustomerAmountToUSD(Customer customer) {
		CurrencyRatesResponse currencyRatesResponse= currencyRatesService.getCurrencyRates(DateUtils.getCurrentDate(new Date()), DateUtils.getCurrentDate(new Date()));
		BigDecimal usd= new BigDecimal(currencyRatesResponse.getItems().get(0).getUsd());
		
		BigDecimal customerUSDAmount= customer.getAccount().getAmount().divide(usd, 2, RoundingMode.HALF_UP);
		return customerUSDAmount;
		
	}

    SaledCarServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    
    public boolean checkCarStatus(Long carId) {
    	 Optional<Car> optCar= carRepository.findById(carId);
    	 if(optCar.isPresent() && optCar.get().getCarStatusType().name().equals(CarStatusType.SALED.name())) {
    		 return false;
    	 }
    	 return true;
    }
    
    public BigDecimal remainingCustomerAmount(Customer customer, Car car) {
        if (CurrencyType.USD.equals(car.getCurrencyType())) {
            BigDecimal customerUSDAmount = convertCustomerAmountToUSD(customer);
            BigDecimal remainingUSD = customerUSDAmount.subtract(car.getPrice());
            
            CurrencyRatesResponse currencyRates = currencyRatesService.getCurrencyRates(new Date().toString(), new Date().toString());
            BigDecimal usdRate = new BigDecimal(currencyRates.getItems().get(0).getUsd());
            
            return remainingUSD.multiply(usdRate);
        } else if (CurrencyType.TL.equals(car.getCurrencyType())) {
            return customer.getAccount().getAmount().subtract(car.getPrice());
        }
        
        throw new BaseException(new ErrorMessage(MessageType.INVALID_CURRENCY_TYPE, ""));
    }
	
    public boolean checkAmount(DtoSaledCarIU dtoSaledCarIU) {
        Optional<Customer> optCustomer = customerRepository.findById(dtoSaledCarIU.getCustomerId());
        Optional<Car> optCar = carRepository.findById(dtoSaledCarIU.getCarId());
        
        if (optCustomer.isEmpty() || optCar.isEmpty()) {
            return false;
        }
        
        Customer customer = optCustomer.get();
        Car car = optCar.get();
        
        if (CurrencyType.USD.equals(car.getCurrencyType())) {
            BigDecimal customerUSDAmount = convertCustomerAmountToUSD(customer);
            return customerUSDAmount.compareTo(car.getPrice()) >= 0;
        } else if (CurrencyType.TL.equals(car.getCurrencyType())) {
            return customer.getAccount().getAmount().compareTo(car.getPrice()) >= 0;
        }
        
        throw new BaseException(new ErrorMessage(MessageType.INVALID_CURRENCY_TYPE, ""));
    }
	
	private SaledCar createaSaledCar(DtoSaledCarIU dtoSaledCarIU) {
		SaledCar saledCar= new SaledCar();
		saledCar.setCreateTime(new Date());
		
		saledCar.setCustomer(customerRepository.findById(dtoSaledCarIU.getCustomerId()).orElse(null));
		saledCar.setGallerist(galleristRepository.findById(dtoSaledCarIU.getGalleristId()).orElse(null));
		saledCar.setCar(carRepository.findById(dtoSaledCarIU.getCarId()).orElse(null));
		
		return saledCar;
	}

	@Override
	public DtoSaledCar buyCar(DtoSaledCarIU dtoSaledCarIU) {
		if(!checkAmount(dtoSaledCarIU)) {
			throw new BaseException(new ErrorMessage(MessageType.CUSTOMER_AMOUNT_IS_NOT_ENOUGH, ""));
		}
		
		if(!checkCarStatus(dtoSaledCarIU.getCarId())) {
			throw new BaseException(new ErrorMessage(MessageType.CAR_STATUS_IS_ALREADY_SALED, dtoSaledCarIU.getCarId().toString()));
		}
		
		SaledCar saledCar= saledCarRepository.save(createaSaledCar(dtoSaledCarIU));
		Car car= saledCar.getCar();
		car.setCarStatusType(CarStatusType.SALED);
		
		carRepository.save(car);
		
		Customer customer= saledCar.getCustomer();
		customer.getAccount().setAmount(remainingCustomerAmount(customer, car));
		customerRepository.save(customer);
		
		return toDTO(saledCar);
	}

	@Override
	public DtoSaledCar findById(Long id) {
		Optional<SaledCar> opt = saledCarRepository.findById(id);
		if(opt.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		return toDTO(opt.get());
	}

	@Override
	public List<DtoSaledCar> findAll() {
		return saledCarRepository.findAll().stream().map(this::toDTO).toList();
	}

	@Override
	public DtoSaledCar update(DtoSaledCarIU dtoSaledCarIU) {
		if(dtoSaledCarIU.getId() == null) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, "null"));
		}
		Optional<SaledCar> opt = saledCarRepository.findById(dtoSaledCarIU.getId());
		if(opt.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, dtoSaledCarIU.getId().toString()));
		}
		SaledCar saledCar = opt.get();
		saledCar.setCustomer(customerRepository.findById(dtoSaledCarIU.getCustomerId()).orElse(null));
		saledCar.setGallerist(galleristRepository.findById(dtoSaledCarIU.getGalleristId()).orElse(null));
		saledCar.setCar(carRepository.findById(dtoSaledCarIU.getCarId()).orElse(null));
		SaledCar saved = saledCarRepository.save(saledCar);
		return toDTO(saved);
	}

	@Override
	public void deleteById(Long id) {
		Optional<SaledCar> opt = saledCarRepository.findById(id);
		if(opt.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		saledCarRepository.deleteById(id);
	}
	
	public DtoSaledCar toDTO(SaledCar saledCar) {
		DtoSaledCar dtoSaledCar= new DtoSaledCar();
		DtoCar dtoCar= new DtoCar();
		DtoCustomer dtoCustomer= new DtoCustomer();
		DtoGallerist dtoGallerist= new DtoGallerist();
		
		BeanUtils.copyProperties(saledCar, dtoSaledCar);
		BeanUtils.copyProperties(saledCar.getCustomer(), dtoCustomer);
		BeanUtils.copyProperties(saledCar.getCar(), dtoCar);
		BeanUtils.copyProperties(saledCar.getGallerist(), dtoGallerist);

		dtoSaledCar.setCustomer(dtoCustomer);
		dtoSaledCar.setCar(dtoCar);
		dtoSaledCar.setGallerist(dtoGallerist);
		
		return dtoSaledCar;

	}

}
