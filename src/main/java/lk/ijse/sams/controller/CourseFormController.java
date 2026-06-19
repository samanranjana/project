package lk.ijse.sams.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import lk.ijse.sams.bo.custom.CourseBO;
import lk.ijse.sams.bo.custom.impl.CourseBOImpl;
import lk.ijse.sams.DTO.CourseDTO;

import java.util.List;

public class CourseFormController {

    @FXML private TextField txtCourseId;
    @FXML private TextField txtCourseName;
    @FXML private TextField txtDuration;
    @FXML private TextField txtFee;

    @FXML private TableView<CourseDTO> tblCourse;
    @FXML private TableColumn<CourseDTO, String> colId;
    @FXML private TableColumn<CourseDTO, String> colName;
    @FXML private TableColumn<CourseDTO, String> colDuration;
    @FXML private TableColumn<CourseDTO, Double> colFee;

    private final CourseBO courseBO = new CourseBOImpl();

    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("courseId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("courseName"));
        colDuration.setCellValueFactory(new PropertyValueFactory<>("duration"));
        colFee.setCellValueFactory(new PropertyValueFactory<>("fee"));

        loadAllCourses();

        tblCourse.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                txtCourseId.setText(newValue.getCourseId());
                txtCourseName.setText(newValue.getCourseName());
                txtDuration.setText(newValue.getDuration());
                txtFee.setText(String.valueOf(newValue.getFee()));
                txtCourseId.setEditable(false);
            }
        });
    }

    private void loadAllCourses() {
        try {
            List<CourseDTO> allCourses = courseBO.getAllCourses();
            tblCourse.setItems(FXCollections.observableArrayList(allCourses));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        try {
            if (courseBO.saveCourse(new CourseDTO(txtCourseId.getText(), txtCourseName.getText(), txtDuration.getText(), Double.parseDouble(txtFee.getText())))) {
                new Alert(Alert.AlertType.INFORMATION, "Course Saved!").show();
                loadAllCourses();
                clearFields();
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Failed to save!").show();
        }
    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {
        try {
            if (courseBO.updateCourse(new CourseDTO(txtCourseId.getText(), txtCourseName.getText(), txtDuration.getText(), Double.parseDouble(txtFee.getText())))) {
                new Alert(Alert.AlertType.INFORMATION, "Course Updated!").show();
                loadAllCourses();
                clearFields();
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Update failed!").show();
        }
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        try {
            if (courseBO.deleteCourse(txtCourseId.getText())) {
                new Alert(Alert.AlertType.INFORMATION, "Course Deleted!").show();
                loadAllCourses();
                clearFields();
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Delete failed!").show();
        }
    }

    @FXML
    void btnClearOnAction(ActionEvent event) {
        clearFields();
    }

    @FXML
    void btnBackOnAction(ActionEvent event) {
        try {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/com/example/demo/MainDashboardForm.fxml"))));
            stage.setTitle("SAMS - Main Dashboard");
            stage.centerOnScreen();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void clearFields() {
        txtCourseId.clear();
        txtCourseName.clear();
        txtDuration.clear();
        txtFee.clear();
        txtCourseId.setEditable(true);
    }
}