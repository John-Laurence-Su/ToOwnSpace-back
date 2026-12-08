package com.it342G02.service;

import org.springframework.stereotype.Service;
import com.it342G02.Repository.BadgeRepository;
import com.it342G02.entity.BadgeEntity;

@Service
public class BadgeService extends AbstractCrudService<BadgeEntity> {
    public BadgeService(BadgeRepository repository) {
        super(repository, "badgeId", "Badge");
    }
}