package com.efecandonmez.controller;

import com.efecandonmez.dto.DtoUser;
import com.efecandonmez.dto.DtoUserIU;
import java.util.List;

public interface IRestUserController {

    RootEntity<DtoUser> saveUser(DtoUserIU dtoUserIU);

    RootEntity<DtoUser> getUser(Long id);

    RootEntity<List<DtoUser>> getAllUsers();

    RootEntity<DtoUser> updateUser(DtoUserIU dtoUserIU);

    RootEntity<Void> deleteUser(Long id);
}


