package com.it342G02.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.it342G02.entity.StudyRoomEntity;
import com.it342G02.service.StudyRoomService;

@RestController
@RequestMapping("/api/study-rooms")
public class StudyRoomController extends AbstractCrudController<StudyRoomEntity> {
    public StudyRoomController(StudyRoomService service) {
        super(service);
    }
}