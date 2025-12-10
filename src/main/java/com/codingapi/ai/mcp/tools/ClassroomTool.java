package com.codingapi.ai.mcp.tools;

import com.alibaba.fastjson2.JSON;
import com.codingapi.ai.mcp.entity.Classroom;
import com.codingapi.ai.mcp.repository.ClassroomRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@AllArgsConstructor
public class ClassroomTool implements ToolProvider {

    private final ClassroomRepository classroomRepository;

    @Tool(description = "获取班级列表")
    public String classList() {
        log.info("classList->{}");
        List<Classroom> classrooms = classroomRepository.findAll();
        return JSON.toJSONString(classrooms);
    }
}
