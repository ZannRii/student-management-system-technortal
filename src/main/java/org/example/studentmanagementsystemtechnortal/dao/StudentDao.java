package org.example.studentmanagementsystemtechnortal.dao;

import org.example.studentmanagementsystemtechnortal.db.DBConfig;
import org.example.studentmanagementsystemtechnortal.entity.Student;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class StudentDao {
    private JdbcTemplate jdbcTemplate = DBConfig.getJdbcTemplate();
    public List<Student> getAllStudents(){
        return jdbcTemplate.query("select * from student", new BeanPropertyRowMapper<>(Student.class));
    }
    //insert
    public void insert(Student student) {
        jdbcTemplate.update("insert into student(name,age,address,create_time) values(?,?,?,now())",student.getName(),student.getAge(),student.getAddress());
    }
     //update
    public void updateStudent(Student student) {
        jdbcTemplate.update("update student set name = ?, age = ?, address = ? where id = ?",student.getName(), student.getAge(), student.getAddress(), student.getId());
    }
    //delete
    public void delete(int id) {
        jdbcTemplate.update("delete from student where  id = ?",id);
    }


}
