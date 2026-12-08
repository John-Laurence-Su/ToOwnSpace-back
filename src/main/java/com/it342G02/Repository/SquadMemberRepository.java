package com.it342G02.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.it342G02.entity.SquadMemberEntity;

public interface SquadMemberRepository extends JpaRepository<SquadMemberEntity, Integer> {
}