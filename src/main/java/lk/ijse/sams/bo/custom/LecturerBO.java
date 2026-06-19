package lk.ijse.sams.bo.custom;

import lk.ijse.sams.DTO.LecturerDTO;
import java.sql.SQLException;
import java.util.ArrayList;

public interface LecturerBO {
    boolean saveLecturer(LecturerDTO dto) throws SQLException, ClassNotFoundException;
    boolean updateLecturer(LecturerDTO dto) throws SQLException, ClassNotFoundException;
    boolean deleteLecturer(String id) throws SQLException, ClassNotFoundException;
    ArrayList<LecturerDTO> getAllLecturers() throws SQLException, ClassNotFoundException;
}