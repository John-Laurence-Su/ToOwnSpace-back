package com.it342G02.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.it342G02.entity.BadgeEntity;
import com.it342G02.service.BadgeService;

@RestController
@RequestMapping("/api/badges")
public class BadgeController extends AbstractCrudController<BadgeEntity> {
    public BadgeController(BadgeService service) {
        super(service);
    }
}