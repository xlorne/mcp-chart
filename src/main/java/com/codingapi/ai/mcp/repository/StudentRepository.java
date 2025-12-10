package com.codingapi.ai.mcp.repository;

import com.codingapi.ai.mcp.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student,Integer> {

    List<Student> findStudentByClassId(int classId);

}
