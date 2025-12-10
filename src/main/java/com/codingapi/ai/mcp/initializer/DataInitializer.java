package com.codingapi.ai.mcp.initializer;

import com.codingapi.ai.mcp.entity.Classroom;
import com.codingapi.ai.mcp.entity.Student;
import com.codingapi.ai.mcp.repository.ClassroomRepository;
import com.codingapi.ai.mcp.repository.StudentRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
@AllArgsConstructor
public class DataInitializer implements InitializingBean {

    private final StudentRepository studentRepository;
    private final ClassroomRepository classroomRepository;


    public void initData(){
        for(int i=0;i<10;i++){
            Classroom classroom = new Classroom();
            classroom.setName("一年级"+(i+1)+"班");
            classroomRepository.save(classroom);

            Random random = new Random();

            for(int j=0;j<40;j++){
                Student student = new Student();
                student.setClassId(classroom.getId());
                student.setName((i+1)+"名"+j);
                student.setAge(random.nextInt(20));
                student.setGender(random.nextInt(10)%2==0?1:0);
                studentRepository.save(student);
            }
        }
    }


    @Override
    public void afterPropertiesSet() throws Exception {
        long total = studentRepository.count();
        if(total==0){
            this.initData();
        }
    }
}
