package com.codingapi.ai.mcp.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Comment;

@Setter
@Getter
@Entity
@Table(name = "t_class")
@Comment("班级信息")
public class Classroom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Comment("编号")
    private Integer id;

    @Comment("班级名称")
    @Column(unique = true)
    private String name;
}
