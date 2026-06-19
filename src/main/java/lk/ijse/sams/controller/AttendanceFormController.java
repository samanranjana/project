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
import lk.ijse.sams.bo.custom.AttendanceBO;
import lk.ijse.sams.bo.custom.impl.AttendanceBOImpl;
import lk.ijse.sams.DTO.AttendanceDTO;

public class AttendanceFormController {

    @FXML private TextField txtAttendanceId, txtStudentId, txtSessionId;
    @FXML private ComboBox<String> cmbStatus;
    @FXML private TableView<AttendanceDTO> tblAttendance;
    @FXML private TableColumn<AttendanceDTO, String> colId, colStudentId, colSessionId, colStatus;

    private final AttendanceBO attendanceBO = new AttendanceBOImpl();

    public void initialize() {
        cmbStatus.setItems(FXCollections.observableArrayList("Present", "Absent"));
        colId.setCellValueFactory(new PropertyValueFactory<>("attendanceId"));
        colStudentId.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        colSessionId.setCellValueFactory(new PropertyValueFactory<>("sessionId"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        loadAllAttendance();
    }

    private void loadAllAttendance() {
        try {
            tblAttendance.setItems(FXCollections.observableArrayList(attendanceBO.getAllAttendance()));
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        try {
            attendanceBO.saveAttendance(new AttendanceDTO(txtAttendanceId.getText(), txtStudentId.getText(), txtSessionId.getText(), cmbStatus.getValue()));
            loadAllAttendance();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    void btnClearOnAction(ActionEvent event) {
        txtAttendanceId.clear();
        txtStudentId.clear();
        txtSessionId.clear();
        cmbStatus.setValue(null);
    }

    @FXML
    void btnBackOnAction(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/com/example/demo/MainDashboardForm.fxml"))));
        stage.show();
    }
}