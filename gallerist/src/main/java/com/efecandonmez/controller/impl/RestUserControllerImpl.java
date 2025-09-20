package com.efecandonmez.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

import com.efecandonmez.controller.IRestUserController;
import com.efecandonmez.controller.RestBaseController;
import com.efecandonmez.controller.RootEntity;
import com.efecandonmez.dto.DtoUser;
import com.efecandonmez.dto.DtoUserIU;
import com.efecandonmez.service.IUserService;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/rest/api/user")
public class RestUserControllerImpl extends RestBaseController implements IRestUserController {

    @Autowired
    private IUserService userService;

    @PostMapping("/save")
    @Override
    public RootEntity<DtoUser> saveUser(@Valid @RequestBody DtoUserIU dtoUserIU) {
        return ok(userService.saveUser(dtoUserIU));
    }

    @GetMapping("/get/{id}")
    @Override
    public RootEntity<DtoUser> getUser(@PathVariable("id") Long id) {
        return ok(userService.findById(id));
    }

    @GetMapping("/getAll")
    @Override
    public RootEntity<List<DtoUser>> getAllUsers() {
        return ok(userService.findAll());
    }

    @PutMapping("/update")
    @Override
    public RootEntity<DtoUser> updateUser(@Valid @RequestBody DtoUserIU dtoUserIU) {
        return ok(userService.update(dtoUserIU));
    }

    @DeleteMapping("/delete/{id}")
    @Override
    public RootEntity<Void> deleteUser(@PathVariable("id") Long id) {
        userService.deleteById(id);
        return ok(null);
    }
}


