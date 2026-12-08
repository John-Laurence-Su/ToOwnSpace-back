package com.it342G02.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.it342G02.entity.BadgeAwardEntity;
import com.it342G02.service.BadgeAwardService;

@RestController
@RequestMapping("/api/badge-awards")
public class BadgeAwardController extends AbstractCrudController<BadgeAwardEntity> {
    public BadgeAwardController(BadgeAwardService service) {
        super(service);
    }
}