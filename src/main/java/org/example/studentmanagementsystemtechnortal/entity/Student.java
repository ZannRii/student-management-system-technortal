package org.example.studentmanagementsystemtechnortal.entity;

import lombok.*;

import java.time.LocalDateTime;
@ToString
@Getter
@Setter
public class Student {
    private int id;
    private String name;
    private String address;
    private int age;
    private LocalDateTime create_time;
    private LocalDateTime update_time;
    private String create_user;
    private String update_user;
    public Student(){

    }
}
