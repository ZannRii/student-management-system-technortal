package org.example.studentmanagementsystemtechnortal.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.example.studentmanagementsystemtechnortal.common.CommonUtil;
import org.example.studentmanagementsystemtechnortal.dao.StudentDao;
import org.example.studentmanagementsystemtechnortal.entity.Student;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.ResourceBundle;

public class HomeController implements Initializable {

    @FXML
    private TableColumn<Student, Void> actionColumn;

    @FXML
    private Button addNewStudentBtn;

    @FXML
    private TableColumn<Student, String> addressColumn;

    @FXML
    private TableColumn<Student, String> nameColumn;

    @FXML
    private TableColumn<Student, Integer> noColumn;
    @FXML
    private TableColumn<Student, LocalDateTime> createTimeColumn;
    @FXML
    private Button studentMenuBtn;

    @FXML
    private VBox tableParent;

    @FXML
    private TableView<Student> tableView;

    @FXML
    private Button teachersMenuBtn;
    private StudentDao studentDao = new StudentDao();

    @FXML
    void addNewStudentBtnClicked(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/org/example/studentmanagementsystemtechnortal/common/student-create.fxml"));
        Parent parent = fxmlLoader.load();
//        StudentCreateController studentCreateController = fxmlLoader.getController();
//        studentCreateController.giveStudent(student);
        Stage stage = new Stage();
        stage.setScene(new Scene(parent));
        stage.setTitle("Create Student");
        stage.setResizable(false);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
        loadStudents();
    }

    @FXML
    void studentMenuBtnClicked(ActionEvent event) {
         tableParent.getChildren().clear();
         tableParent.getChildren().addAll(addNewStudentBtn,tableView);
    }

    @FXML
    void teachersMenuBtnClicked(ActionEvent event) {
        Label label = new Label("Teacher Table");
        tableParent.getChildren().clear();
        tableParent.getChildren().add(label);

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        noColumn.setCellFactory(col -> new TableCell<>(){
                    @Override
                    protected void updateItem(Integer item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty || getIndex()  >= tableView.getItems().size()){
                            setText(null);
                        }else {
                            setText(String.valueOf(getIndex() + 1));
                        }
                    }
                }
        );
        nameColumn.setCellValueFactory(new  PropertyValueFactory<Student,String>("name"));
        addressColumn.setCellValueFactory(new  PropertyValueFactory<Student,String>("address"));
        createTimeColumn.setCellValueFactory(new PropertyValueFactory<>("create_time"));
        createTimeColumn.setCellFactory(col -> new TableCell<>(){
            private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

            @Override
            protected void updateItem(LocalDateTime item ,boolean empty) {
                super.updateItem(item, empty);
                if (empty){
                    setText(null);
                }else {
                    setText(formatter.format(item));
                }
            }
        });
        actionColumn.setCellFactory(col -> new TableCell<>(){
            private Button editButton = new Button("Edit");
            private Button deleteButton = new Button("Delete");
            private HBox hBox = new HBox(10,editButton,deleteButton);
            {
                editButton.setOnAction( event -> {
                    Student student =  getTableView().getItems().get(getIndex());
                    try {
                        showEditPanel(student);
                    } catch (IOException e) {
                        System.out.println(e.getMessage());
                        throw new RuntimeException(e);
                    }
                    System.out.println("Edit" + student);
                });
                deleteButton.setOnAction( event -> {
                    Student student =  getTableView().getItems().get(getIndex());
                    studentDao.delete(student.getId());
                    loadStudents();
                    System.out.println("Delete" + student);
                });
            }
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item,empty);
                if (empty) {
                    setGraphic(null);
                }else {
                    setGraphic(hBox);
                }
            }
        });
        loadStudents();
    }
    private void loadStudents() {
        List<Student> studentList = studentDao.getAllStudents();
        ObservableList<Student> observableList = FXCollections.observableList(studentList);
        tableView.setItems(observableList);
    }

    private void showEditPanel(Student student) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/org/example/studentmanagementsystemtechnortal/common/student-edit.fxml"));
        Parent parent = fxmlLoader.load();
        StudentEditController studentEditController = fxmlLoader.getController();
        studentEditController.giveStudent(student);
        Stage stage = new Stage();
        stage.setScene(new Scene(parent));
        stage.setTitle("Edit Student");
        stage.setResizable(false);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
        loadStudents();


    }
}
