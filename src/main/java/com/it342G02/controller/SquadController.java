package com.it342G02.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.it342G02.entity.SquadEntity;
import com.it342G02.service.SquadService;

@RestController
@RequestMapping("/item/api")
@CrossOrigin(origins = "http://localhost:3000")
public class SquadController {

    private final SquadService squadService;

    public SquadController(SquadService squadService) {
        this.squadService = squadService;
    }

    @GetMapping("/printAuthor")
    public String printAuthor() {
        return "Author: Toownspace";
    }

    @PostMapping("/postNewItem")
    public SquadEntity postSquad(@RequestBody SquadEntity squad) {
        return squadService.postSquad(squad);
    }

    @GetMapping("/getAllSquad")
    public List<SquadEntity> getAllSquad() {
        return squadService.getAllSquad();
    }

    @PutMapping("/putSquad")
    public SquadEntity putSquad(@RequestParam int id, @RequestBody SquadEntity newSquadDetails) {
        return squadService.putSquad(id, newSquadDetails);
    }

    @DeleteMapping("/deleteItem/{id}")
    public String deleteSquad(@PathVariable int id) {
        return squadService.deleteSquad(id);
    }
}
