package com.it342G02.service;

import org.springframework.stereotype.Service;
import com.it342G02.Repository.StudyRoomRepository;
import com.it342G02.entity.StudyRoomEntity;

@Service
public class StudyRoomService extends AbstractCrudService<StudyRoomEntity> {
    public StudyRoomService(StudyRoomRepository repository) {
        super(repository, "studyRoomId", "Study room");
    }
}