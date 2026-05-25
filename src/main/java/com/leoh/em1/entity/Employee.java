package com.leoh.em1.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

// 員工
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "employee")
// 🟢 關鍵修正：加上這行，告訴 Jackson 轉 JSON 時，絕對不要去碰 Hibernate 的延遲載入代理屬性
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler"})
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    private String email;

    private Integer gender; // 0: 女, 1: 男

    // 🟢自動維護多對一的外鍵關係
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;

    // 🟢這裡可以在欄位直接給預設值，免去寫死在手動建構子裡的麻煩
    @DateTimeFormat(pattern = "yyyy-MM-dd") // 🟢 加上這行，告訴 Spring 怎麼解析 HTML 的日期
    @Temporal(TemporalType.DATE)
    private Date birthday = new Date();
}
