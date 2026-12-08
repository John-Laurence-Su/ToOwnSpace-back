package com.it342G02.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.it342G02.entity.RoomParticipantEntity;
import com.it342G02.service.RoomParticipantService;

@RestController
@RequestMapping("/api/room-participants")
public class RoomParticipantController extends AbstractCrudController<RoomParticipantEntity> {
    public RoomParticipantController(RoomParticipantService service) {
        super(service);
    }
}