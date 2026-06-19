package lk.ijse.sams.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import javafx.scene.Node;

public class MainDashboardFormController {

    private void navigate(ActionEvent event, String fxmlPath, String title) {
        try {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource(fxmlPath))));
            stage.setTitle(title);
            stage.centerOnScreen();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "UI Loading Error!").show();
        }
    }

    @FXML
    void btnStudentOnAction(ActionEvent event) {
        // ඊළඟට හදන Student Form එකට ලින්ක් කිරීම
        navigate(event, "/com/example/demo/StudentForm.fxml", "Manage Students");
    }

    @FXML
    void btnCourseOnAction(ActionEvent event) {
        // Course Form එකට ලින්ක් කිරීම
        navigate(event, "/com/example/demo/CourseForm.fxml", "Manage Courses");
    }

    @FXML
    void btnLecturerOnAction(ActionEvent event) {
        new Alert(Alert.AlertType.INFORMATION, "Lecturer Module Coming Soon!").show();
    }

    @FXML
    void btnSessionOnAction(ActionEvent event) {
        new Alert(Alert.AlertType.INFORMATION, "Session Module Coming Soon!").show();
    }

    @FXML
    void btnAttendanceOnAction(ActionEvent event) {
        new Alert(Alert.AlertType.INFORMATION, "Attendance Module Coming Soon!").show();
    }

    @FXML
    void btnLogoutOnAction(ActionEvent event) {
        navigate(event, "/com/example/demo/LoginForm.fxml", "SAMS Login");
    }
}