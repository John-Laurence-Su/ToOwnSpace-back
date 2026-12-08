package com.it342G02.service;

import org.springframework.stereotype.Service;
import com.it342G02.Repository.BadgeAwardRepository;
import com.it342G02.entity.BadgeAwardEntity;

@Service
public class BadgeAwardService extends AbstractCrudService<BadgeAwardEntity> {
    public BadgeAwardService(BadgeAwardRepository repository) {
        super(repository, "badgeAwardId", "Badge award");
    }
}