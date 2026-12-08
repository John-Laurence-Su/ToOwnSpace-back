package com.it342G02.service;

import org.springframework.stereotype.Service;
import com.it342G02.Repository.SquadMemberRepository;
import com.it342G02.entity.SquadMemberEntity;

@Service
public class SquadMemberService extends AbstractCrudService<SquadMemberEntity> {
    public SquadMemberService(SquadMemberRepository repository) {
        super(repository, "squadMemberId", "Squad member");
    }
}