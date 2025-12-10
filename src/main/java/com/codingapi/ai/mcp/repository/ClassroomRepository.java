package com.codingapi.ai.mcp.repository;

import com.codingapi.ai.mcp.entity.Classroom;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClassroomRepository extends JpaRepository<Classroom,Integer> {

    Classroom getClassroomByName(String name);

}
