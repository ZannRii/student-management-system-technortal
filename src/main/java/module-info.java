module org.example.studentmanagementsystemtechnortal {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.studentmanagementsystemtechnortal to javafx.fxml;
    exports org.example.studentmanagementsystemtechnortal;
}