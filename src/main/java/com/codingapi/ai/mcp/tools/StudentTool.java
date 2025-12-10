package com.codingapi.ai.mcp.tools;

import com.alibaba.fastjson2.JSON;
import com.codingapi.ai.mcp.entity.Classroom;
import com.codingapi.ai.mcp.entity.Student;
import com.codingapi.ai.mcp.repository.ClassroomRepository;
import com.codingapi.ai.mcp.repository.StudentRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@AllArgsConstructor
public class StudentTool implements ToolProvider {

    private final ClassroomRepository classroomRepository;
    private final StudentRepository studentRepository;

    @Tool(description = "统计班级下的学生性别分布")
    public String studentList(@ToolParam(description = "班级名称") String name) {
        log.info("studentList->{}",name);
        Classroom classroom = classroomRepository.getClassroomByName(name);
        if(classroom==null){
            return "抱歉，您查询的班级名称不存在，请核实班级的名称信息";
        }
        List<Student> students = studentRepository.findStudentByClassId(classroom.getId());
        long total = students.size();
        long manCount = students.stream().filter(Student::isMan).count();
        return "男生:"+manCount+",女生:"+(total-manCount);
    }
}
