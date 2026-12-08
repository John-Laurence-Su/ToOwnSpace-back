package com.it342G02.service;

import org.springframework.stereotype.Service;
import com.it342G02.Repository.ChallengeAttemptRepository;
import com.it342G02.entity.ChallengeAttemptEntity;

@Service
public class ChallengeAttemptService extends AbstractCrudService<ChallengeAttemptEntity> {
    public ChallengeAttemptService(ChallengeAttemptRepository repository) {
        super(repository, "challengeAttemptId", "Challenge attempt");
    }
}