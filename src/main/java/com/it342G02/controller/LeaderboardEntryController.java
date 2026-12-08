package com.it342G02.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.it342G02.entity.LeaderboardEntryEntity;
import com.it342G02.service.LeaderboardEntryService;

@RestController
@RequestMapping("/api/leaderboard-entries")
public class LeaderboardEntryController extends AbstractCrudController<LeaderboardEntryEntity> {
    public LeaderboardEntryController(LeaderboardEntryService service) {
        super(service);
    }
}