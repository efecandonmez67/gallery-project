package com.efecandonmez.service;

import com.efecandonmez.dto.DtoUser;
import com.efecandonmez.dto.DtoUserIU;
import java.util.List;

public interface IUserService {

    DtoUser saveUser(DtoUserIU dtoUserIU);

    DtoUser findById(Long id);

    List<DtoUser> findAll();

    DtoUser update(DtoUserIU dtoUserIU);

    void deleteById(Long id);
}


