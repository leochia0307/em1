package com.leoh.em1.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data                 // 自動生成 Getter, Setter, toString, equals, hashCode
@NoArgsConstructor    // 自動生成無參建構子 (JPA 必備)
@AllArgsConstructor   // 自動生成全參數建構子
@Entity
@Table(name = "department")
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler"})
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @Column(name = "department_name", nullable = false)
    private String departmentName;
}