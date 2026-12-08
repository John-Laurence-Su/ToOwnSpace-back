package com.it342G02.service;

import org.springframework.stereotype.Service;
import com.it342G02.Repository.UserRepository;
import com.it342G02.entity.UserEntity;

@Service
public class UserService extends AbstractCrudService<UserEntity> {
    public UserService(UserRepository repository) {
        super(repository, "userId", "User");
    }
}