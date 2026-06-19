package lk.ijse.sams.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import lk.ijse.sams.bo.custom.StudentBO;
import lk.ijse.sams.bo.custom.impl.StudentBOImpl;
import lk.ijse.sams.DTO.StudentDTO;

public class StudentFormController {

    @FXML private TextField txtStudentId, txtStudentName, txtEmail, txtContact;
    @FXML private TableView<StudentDTO> tblStudent;
    @FXML private TableColumn<StudentDTO, String> colId, colName, colEmail, colContact;

    private final StudentBO studentBO = new StudentBOImpl();

    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colContact.setCellValueFactory(new PropertyValueFactory<>("contact"));
        loadAllStudents();
    }

    private void loadAllStudents() {
        try {
            tblStudent.setItems(FXCollections.observableArrayList(studentBO.getAllStudents()));
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        try {
            studentBO.saveStudent(new StudentDTO(txtStudentId.getText(), txtStudentName.getText(), txtEmail.getText(), txtContact.getText()));
            loadAllStudents();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    void btnBackOnAction(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/com/example/demo/MainDashboardForm.fxml"))));
        stage.show();
    }
}