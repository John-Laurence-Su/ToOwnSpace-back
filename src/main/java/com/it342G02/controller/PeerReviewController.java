package com.it342G02.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.it342G02.entity.PeerReviewEntity;
import com.it342G02.service.PeerReviewService;

@RestController
@RequestMapping("/api/peer-reviews")
public class PeerReviewController extends AbstractCrudController<PeerReviewEntity> {
    public PeerReviewController(PeerReviewService service) {
        super(service);
    }
}