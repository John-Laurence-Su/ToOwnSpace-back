package com.it342G02.service;

import org.springframework.stereotype.Service;
import com.it342G02.Repository.RoomParticipantRepository;
import com.it342G02.entity.RoomParticipantEntity;

@Service
public class RoomParticipantService extends AbstractCrudService<RoomParticipantEntity> {
    public RoomParticipantService(RoomParticipantRepository repository) {
        super(repository, "roomParticipantId", "Room participant");
    }
}