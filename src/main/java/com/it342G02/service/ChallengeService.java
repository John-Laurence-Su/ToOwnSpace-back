package com.it342G02.service;

import org.springframework.stereotype.Service;
import com.it342G02.Repository.ChallengeRepository;
import com.it342G02.entity.ChallengeEntity;

@Service
public class ChallengeService extends AbstractCrudService<ChallengeEntity> {
    public ChallengeService(ChallengeRepository repository) {
        super(repository, "challengeId", "Challenge");
    }
}