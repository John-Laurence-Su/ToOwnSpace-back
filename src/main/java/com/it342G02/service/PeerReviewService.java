package com.it342G02.service;

import org.springframework.stereotype.Service;
import com.it342G02.Repository.PeerReviewRepository;
import com.it342G02.entity.PeerReviewEntity;

@Service
public class PeerReviewService extends AbstractCrudService<PeerReviewEntity> {
    public PeerReviewService(PeerReviewRepository repository) {
        super(repository, "peerReviewId", "Peer review");
    }
}