package lk.ijse.sams.bo.custom;

import lk.ijse.sams.DTO.StudentDTO;
import java.sql.SQLException;
import java.util.ArrayList;

public interface StudentBO {
    boolean saveStudent(StudentDTO dto) throws SQLException, ClassNotFoundException;
    boolean updateStudent(StudentDTO dto) throws SQLException, ClassNotFoundException;
    boolean deleteStudent(String id) throws SQLException, ClassNotFoundException;
    ArrayList<StudentDTO> getAllStudents() throws SQLException, ClassNotFoundException;
}
