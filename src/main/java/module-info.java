module org.example.studentmanagementsystemtechnortal {
    requires javafx.controls;
    requires javafx.fxml;
    requires spring.jdbc;
    requires com.zaxxer.hikari;
    requires static lombok;


    opens org.example.studentmanagementsystemtechnortal to javafx.fxml;
    exports org.example.studentmanagementsystemtechnortal;
    exports org.example.studentmanagementsystemtechnortal.controller;
    exports org.example.studentmanagementsystemtechnortal.entity;
    opens org.example.studentmanagementsystemtechnortal.controller to javafx.fxml;
}