package com.it342G02.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.it342G02.entity.ContentAssetEntity;
import com.it342G02.service.ContentAssetService;

@RestController
@RequestMapping("/api/content-assets")
public class ContentAssetController extends AbstractCrudController<ContentAssetEntity> {
    public ContentAssetController(ContentAssetService service) {
        super(service);
    }
}