package com.it342G02.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.it342G02.entity.SquadEntity;
import com.it342G02.exception.NameErrorResponse;
import com.it342G02.exception.NameNotFoundException;
import com.it342G02.Repository.SquadRepository;

@Service
public class SquadService {

    private final SquadRepository squadRepository;

    public SquadService(SquadRepository squadRepository) {
        this.squadRepository = squadRepository;
    }

    public SquadEntity postSquad(SquadEntity squad) {
        return squadRepository.save(squad);
    }

    public List<SquadEntity> getAllSquad() {
        return squadRepository.findAll();
    }

    public SquadEntity putSquad(int id, SquadEntity newSquadDetails) {
        SquadEntity squad = squadRepository.findById(id)
                .orElseThrow(() -> new NameNotFoundException("Squad " + id + " does not exist!"));

        squad.setName(newSquadDetails.getName());
        squad.setCreatedBy(newSquadDetails.getCreatedBy());
        squad.setSquadXp(newSquadDetails.getSquadXp());
        squad.setCreatedAt(newSquadDetails.getCreatedAt());

        return squadRepository.save(squad);
    }

    public String deleteSquad(int id) {
        if (!squadRepository.existsById(id)) {
            throw new NameNotFoundException("Squad " + id + " does not exist!");
        }

        squadRepository.deleteById(id);
        return "Squad " + id + " is successfully deleted!";
    }

    @ExceptionHandler(NameNotFoundException.class)
    public ResponseEntity<NameErrorResponse> handleException(NameNotFoundException ex) {
        NameErrorResponse error = new NameErrorResponse();
        error.setStatus(HttpStatus.NOT_FOUND.value());
        error.setMessage(ex.getMessage());
        error.setTimestamp(System.currentTimeMillis());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<NameErrorResponse> handleException(Exception ex) {
        NameErrorResponse error = new NameErrorResponse();
        error.setStatus(HttpStatus.BAD_REQUEST.value());
        error.setMessage(ex.getMessage());
        error.setTimestamp(System.currentTimeMillis());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
}

