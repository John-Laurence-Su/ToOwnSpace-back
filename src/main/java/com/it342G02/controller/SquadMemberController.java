package com.it342G02.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.it342G02.entity.SquadMemberEntity;
import com.it342G02.service.SquadMemberService;

@RestController
@RequestMapping("/api/squad-members")
public class SquadMemberController extends AbstractCrudController<SquadMemberEntity> {
    public SquadMemberController(SquadMemberService service) {
        super(service);
    }
}