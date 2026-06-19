package lk.ijse.sams.bo.custom;

import lk.ijse.sams.DTO.CourseDTO;
import java.sql.SQLException;
import java.util.ArrayList;

public interface CourseBO {
    boolean saveCourse(CourseDTO dto) throws SQLException, ClassNotFoundException;
    boolean updateCourse(CourseDTO dto) throws SQLException, ClassNotFoundException;
    boolean deleteCourse(String id) throws SQLException, ClassNotFoundException;
    ArrayList<CourseDTO> getAllCourses() throws SQLException, ClassNotFoundException;
}