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
@Table(name = "badge_award")
public class BadgeAwardEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "badge_award_id")
    private Integer badgeAwardId;

    @Column(name = "badge_id")
    private Integer badgeId;

    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "awarded_at")
    private LocalDateTime awardedAt;
}