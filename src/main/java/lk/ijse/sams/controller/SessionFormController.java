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
import lk.ijse.sams.bo.custom.SessionBO;
import lk.ijse.sams.bo.custom.impl.SessionBOImpl;
import lk.ijse.sams.DTO.SessionDTO;

public class SessionFormController {

    @FXML private TextField txtSessionId, txtCourseId, txtTime;
    @FXML private DatePicker datePicker;
    @FXML private TableView<SessionDTO> tblSession;
    @FXML private TableColumn<SessionDTO, String> colId, colCourseId, colDate, colTime;

    private final SessionBO sessionBO = new SessionBOImpl();

    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("sessionId"));
        colCourseId.setCellValueFactory(new PropertyValueFactory<>("courseId"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colTime.setCellValueFactory(new PropertyValueFactory<>("time"));
        loadAllSessions();
    }

    private void loadAllSessions() {
        try {
            tblSession.setItems(FXCollections.observableArrayList(sessionBO.getAllSessions()));
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        try {
            sessionBO.saveSession (new SessionDTO(txtSessionId.getText(), txtCourseId.getText(), datePicker.getValue().toString(), txtTime.getText()));
            loadAllSessions();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    void btnBackOnAction(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/com/example/demo/MainDashboardForm.fxml"))));
        stage.show();
    }

    private class SessionDTO {
        public SessionDTO(String text, String text1, String string, String text2) {
        }
    }
}