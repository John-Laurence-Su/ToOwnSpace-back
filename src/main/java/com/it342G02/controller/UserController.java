package com.it342G02.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.it342G02.entity.UserEntity;
import com.it342G02.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController extends AbstractCrudController<UserEntity> {
    public UserController(UserService service) {
        super(service);
    }
}