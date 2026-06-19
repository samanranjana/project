package lk.ijse.sams.bo.custom.impl;

import lk.ijse.sams.bo.custom.AttendanceBO;
import lk.ijse.sams.dao.custom.AttendanceDAO;
import lk.ijse.sams.dao.custom.impl.AttendanceDAOImpl;
import lk.ijse.sams.DTO.AttendanceDTO;
import lk.ijse.sams.entity.Attendance;
import java.sql.SQLException;
import java.util.ArrayList;

public class AttendanceBOImpl implements AttendanceBO {

    private final AttendanceDAO attendanceDAO = new AttendanceDAOImpl();

    @Override
    public boolean saveAttendance(AttendanceDTO dto) throws SQLException, ClassNotFoundException {
        return attendanceDAO.add(new Attendance(dto.getAttendanceId(), dto.getSessionId(), dto.getRegNumber(), dto.getStatus()));
    }

    @Override
    public boolean updateAttendance(AttendanceDTO dto) throws SQLException, ClassNotFoundException {
        return attendanceDAO.update(new Attendance(dto.getAttendanceId(), dto.getSessionId(), dto.getRegNumber(), dto.getStatus()));
    }

    @Override
    public boolean deleteAttendance(String id) throws SQLException, ClassNotFoundException {
        return attendanceDAO.delete(id);
    }

    @Override
    public ArrayList<AttendanceDTO> getAllAttendance() throws SQLException, ClassNotFoundException {
        ArrayList<Attendance> allEntities = attendanceDAO.getAll();
        ArrayList<AttendanceDTO> allDTOs = new ArrayList<>();
        for (Attendance a : allEntities) {
            allDTOs.add(new AttendanceDTO(a.getAttendanceId(), a.getSessionId(), a.getRegNumber(), a.getStatus()));
        }
        return allDTOs;
    }
}