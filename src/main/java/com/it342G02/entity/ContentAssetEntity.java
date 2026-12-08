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
@Table(name = "content_asset")
public class ContentAssetEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "content_asset_id")
    private Integer contentAssetId;

    @Column(name = "title")
    private String title;

    @Column(name = "asset_type")
    private String assetType;

    @Column(name = "source_url")
    private String sourceUrl;

    @Column(name = "uploaded_by_user_id")
    private Integer uploadedByUserId;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}