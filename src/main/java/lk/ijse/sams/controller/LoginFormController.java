package lk.ijse.sams.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import lk.ijse.sams.bo.custom.UserBO;
import lk.ijse.sams.bo.custom.impl.UserBOImpl;
import lk.ijse.sams.DTO.UserDTO;

public class LoginFormController {

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    private final UserBO userBO = new UserBOImpl();

    @FXML
    void btnLoginOnAction(ActionEvent event) {
        String username = txtUsername.getText();
        String password = txtPassword.getText();

        if (username.isEmpty() || password.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill all fields!").show();
            return;
        }

        try {
            UserDTO userDTO = userBO.authenticateUser(username, password);
            if (userDTO != null) {
                new Alert(Alert.AlertType.INFORMATION, "Login Successful! Role: " + userDTO.getRole()).show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Invalid Username or Password!").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Database Error!").show();
        }
    }
}