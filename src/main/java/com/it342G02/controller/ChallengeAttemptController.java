package com.it342G02.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.it342G02.entity.ChallengeAttemptEntity;
import com.it342G02.service.ChallengeAttemptService;

@RestController
@RequestMapping("/api/challenge-attempts")
public class ChallengeAttemptController extends AbstractCrudController<ChallengeAttemptEntity> {
    public ChallengeAttemptController(ChallengeAttemptService service) {
        super(service);
    }
}