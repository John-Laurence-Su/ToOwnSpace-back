package com.it342G02.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.it342G02.entity.ChallengeEntity;
import com.it342G02.service.ChallengeService;

@RestController
@RequestMapping("/api/challenges")
public class ChallengeController extends AbstractCrudController<ChallengeEntity> {
    public ChallengeController(ChallengeService service) {
        super(service);
    }
}