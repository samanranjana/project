package lk.ijse.sams.bo.custom;

import lk.ijse.sams.DTO.AttendanceDTO;
import java.sql.SQLException;
import java.util.ArrayList;

public interface AttendanceBO {
    boolean saveAttendance(AttendanceDTO dto) throws SQLException, ClassNotFoundException;
    boolean updateAttendance(AttendanceDTO dto) throws SQLException, ClassNotFoundException;
    boolean deleteAttendance(String id) throws SQLException, ClassNotFoundException;
    ArrayList<AttendanceDTO> getAllAttendance() throws SQLException, ClassNotFoundException;
}