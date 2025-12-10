package com.codingapi.ai.mcp.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Comment;

@Setter
@Getter
@Entity
@Table(name = "t_student")
@Comment("学生信息表")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Comment("编号")
    private Integer id;

    @Comment("姓名")
    private String name;

    @Comment("性别 0为女，1为男")
    private Integer gender;

    @Comment("年龄")
    private Integer age;

    @Comment("所在班级")
    private Integer classId;

    public boolean isMan() {
        return this.gender == 1;
    }
}
