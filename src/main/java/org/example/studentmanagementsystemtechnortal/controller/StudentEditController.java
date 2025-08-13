package org.example.studentmanagementsystemtechnortal.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.studentmanagementsystemtechnortal.dao.StudentDao;
import org.example.studentmanagementsystemtechnortal.entity.Student;

import java.io.IOException;

public class StudentEditController {

    @FXML
    private TextField addressTextField;

    @FXML
    private TextField ageTextField;

    @FXML
    private Button cancelBtn;

    @FXML
    private TextField nameTextField;

    @FXML
    private Button saveBtn;

    private Student student;
    private StudentDao studentDao = new StudentDao();
    @FXML
    void cancelBtnClicked(ActionEvent event) {
        ((Stage)cancelBtn.getScene().getWindow()).close();
    }

    @FXML
    void saveBtnClicked(ActionEvent event) {
        student.setName(nameTextField.getText());
        student.setAge(Integer.parseInt(ageTextField.getText()));
        student.setAddress(addressTextField.getText());
        studentDao.updateStudent(student);
        ((Stage)saveBtn.getScene().getWindow()).close();

    }

    public void giveStudent(Student student) {
        this.student = student;
        nameTextField.setText(student.getName());
        ageTextField.setText(String.valueOf(student.getAge()));
        addressTextField.setText(student.getAddress());
    }
}
