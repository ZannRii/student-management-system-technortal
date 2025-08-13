package org.example.studentmanagementsystemtechnortal.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.example.studentmanagementsystemtechnortal.common.CommonUtil;
import org.example.studentmanagementsystemtechnortal.dao.StudentDao;
import org.example.studentmanagementsystemtechnortal.entity.Student;

import java.util.List;

public class LoginController {

    @FXML
    private Button loginBtn;

    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField usernameField;
    private StudentDao studentDao = new StudentDao();
    @FXML
    void loginBtnClicked(ActionEvent event) {
        System.out.println("UserName"+ usernameField.getText());
        System.out.println("Password"+ passwordField.getText());
        if (usernameField.getText().contentEquals("admin") && passwordField.getText().contentEquals("0000")){
            CommonUtil.setResizable(true);
            CommonUtil.getPrimaryStage().setScene(new Scene(CommonUtil.loadFxmlLayout("home.fxml")));
        }

    }

}
