module com.example.demo {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires lombok; // ඔයා Lombok පාවිච්චි කරනවා නම් මෙය අනිවාර්යයි

    opens com.example.demo to javafx.fxml;
    opens lk.ijse.sams.controller to javafx.fxml;
    opens lk.ijse.sams.dto to javafx.base; // DTO පැකේජ් එක මෙතනට එකතු කරන්න

    exports com.example.demo;
}