package com.it342G02.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "leaderboard_entry")
public class LeaderboardEntryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "leaderboard_entry_id")
    private Integer leaderboardEntryId;

    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "period")
    private String period;

    @Column(name = "total_xp")
    private Integer totalXp;

    @Column(name = "rank_position")
    private Integer rankPosition;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}