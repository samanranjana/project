package lk.ijse.sams.dao.custom.impl;

import lk.ijse.sams.dao.custom.AttendanceDAO;
import lk.ijse.sams.db.DBConnection;
import lk.ijse.sams.entity.Attendance;
import java.sql.*;
import java.util.ArrayList;

public class AttendanceDAOImpl implements AttendanceDAO {

    @Override
    public boolean add(Attendance entity) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        PreparedStatement pstm = connection.prepareStatement("INSERT INTO attendance VALUES(?, ?, ?, ?)");
        pstm.setString(1, entity.getAttendanceId());
        pstm.setString(2, entity.getSessionId());
        pstm.setString(3, entity.getRegNumber());
        pstm.setString(4, entity.getStatus());
        return pstm.executeUpdate() > 0;
    }

    @Override
    public boolean update(Attendance entity) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        PreparedStatement pstm = connection.prepareStatement("UPDATE attendance SET session_id=?, reg_number=?, status=? WHERE attendance_id=?");
        pstm.setString(1, entity.getSessionId());
        pstm.setString(2, entity.getRegNumber());
        pstm.setString(3, entity.getStatus());
        pstm.setString(4, entity.getAttendanceId());
        return pstm.executeUpdate() > 0;
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        return connection.createStatement().executeUpdate("DELETE FROM attendance WHERE attendance_id='" + id + "'") > 0;
    }

    @Override
    public Attendance search(String id) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        ResultSet rst = connection.createStatement().executeQuery("SELECT * FROM attendance WHERE attendance_id='" + id + "'");
        if (rst.next()) {
            return new Attendance(rst.getString(1), rst.getString(2), rst.getString(3), rst.getString(4));
        }
        return null;
    }

    @Override
    public ArrayList<Attendance> getAll() throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        ResultSet rst = connection.createStatement().executeQuery("SELECT * FROM attendance");
        ArrayList<Attendance> attendanceList = new ArrayList<>();
        while (rst.next()) {
            attendanceList.add(new Attendance(rst.getString(1), rst.getString(2), rst.getString(3), rst.getString(4)));
        }
        return attendanceList;
    }
}