package com.efecandonmez.service.impl;


import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.efecandonmez.dto.DtoUser;
import com.efecandonmez.dto.DtoUserIU;
import com.efecandonmez.exception.BaseException;
import com.efecandonmez.exception.ErrorMessage;
import com.efecandonmez.exception.MessageType;
import com.efecandonmez.model.User;
import com.efecandonmez.repository.UserRepository;
import com.efecandonmez.service.IUserService;

@Service
@Transactional
public class UserServiceImpl implements IUserService {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    private User createUser(DtoUserIU dtoUserIU) {
        User user = new User();
        user.setCreateTime(new Date());
        user.setUsername(dtoUserIU.getUsername());
        user.setPassword(passwordEncoder.encode(dtoUserIU.getPassword()));
        return user;
    }

    @Override
    public DtoUser saveUser(DtoUserIU dtoUserIU) {
        if (userRepository.findByUsername(dtoUserIU.getUsername()).isPresent()) {
            throw new BaseException(new ErrorMessage(MessageType.GENERAL_EXCEPTION, dtoUserIU.getUsername()));
        }
        
        User user = createUser(dtoUserIU);
        User savedUser = userRepository.save(user);
        
        return convertToDto(savedUser);
    }

    @Override
    public DtoUser update(DtoUserIU dtoUserIU) {
        if (dtoUserIU.getId() == null) {
            throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, "null"));
        }
        
        User user = userRepository.findById(dtoUserIU.getId())
            .orElseThrow(() -> new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, dtoUserIU.getId().toString())));
        
        if (dtoUserIU.getUsername() != null) {
            user.setUsername(dtoUserIU.getUsername());
        }
        if (dtoUserIU.getPassword() != null && !dtoUserIU.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(dtoUserIU.getPassword()));
        }
        
        User updatedUser = userRepository.save(user);
        return convertToDto(updatedUser);
    }

    private DtoUser convertToDto(User user) {
        DtoUser dto = new DtoUser();
        dto.setId(user.getId());
        dto.setCreateTime(user.getCreateTime());
        dto.setUsername(user.getUsername());
        return dto;
    }

    @Override
    public DtoUser findById(Long id) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, id.toString())));
        return convertToDto(user);
    }

    @Override
    public List<DtoUser> findAll() {
        return userRepository.findAll().stream()
            .map(this::convertToDto)
            .collect(Collectors.toList());
    }

	@Override
	public void deleteById(Long id) {
		Optional<User> optUser=userRepository.findById(id);
		if(optUser.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		userRepository.deleteById(id);
	}
}