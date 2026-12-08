package com.it342G02.service;

import org.springframework.stereotype.Service;
import com.it342G02.Repository.LeaderboardEntryRepository;
import com.it342G02.entity.LeaderboardEntryEntity;

@Service
public class LeaderboardEntryService extends AbstractCrudService<LeaderboardEntryEntity> {
    public LeaderboardEntryService(LeaderboardEntryRepository repository) {
        super(repository, "leaderboardEntryId", "Leaderboard entry");
    }
}