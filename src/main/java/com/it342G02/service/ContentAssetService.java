package com.it342G02.service;

import org.springframework.stereotype.Service;
import com.it342G02.Repository.ContentAssetRepository;
import com.it342G02.entity.ContentAssetEntity;

@Service
public class ContentAssetService extends AbstractCrudService<ContentAssetEntity> {
    public ContentAssetService(ContentAssetRepository repository) {
        super(repository, "contentAssetId", "Content asset");
    }
}