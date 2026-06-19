package lk.ijse.sams.dao.custom.impl;

import lk.ijse.sams.dao.custom.SessionDAO;
import lk.ijse.sams.db.DBConnection;
import lk.ijse.sams.entity.Session;
import java.sql.*;
import java.util.ArrayList;

public class SessionDAOImpl implements SessionDAO {

    @Override
    public boolean add(Session entity) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        PreparedStatement pstm = connection.prepareStatement("INSERT INTO session VALUES(?, ?, ?, ?, ?)");
        pstm.setString(1, entity.getSessionId());
        pstm.setString(2, entity.getCourseId());
        pstm.setString(3, entity.getLecturerId());
        pstm.setString(4, entity.getDate());
        pstm.setString(5, entity.getTime());
        return pstm.executeUpdate() > 0;
    }

    @Override
    public boolean update(Session entity) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        PreparedStatement pstm = connection.prepareStatement("UPDATE session SET course_id=?, lecturer_id=?, date=?, time=? WHERE session_id=?");
        pstm.setString(1, entity.getCourseId());
        pstm.setString(2, entity.getLecturerId());
        pstm.setString(3, entity.getDate());
        pstm.setString(4, entity.getTime());
        pstm.setString(5, entity.getSessionId());
        return pstm.executeUpdate() > 0;
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        return connection.createStatement().executeUpdate("DELETE FROM session WHERE session_id='" + id + "'") > 0;
    }

    @Override
    public Session search(String id) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        ResultSet rst = connection.createStatement().executeQuery("SELECT * FROM session WHERE session_id='" + id + "'");
        if (rst.next()) {
            return new Session(rst.getString(1), rst.getString(2), rst.getString(3), rst.getString(4), rst.getString(5));
        }
        return null;
    }

    @Override
    public ArrayList<Session> getAll() throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        ResultSet rst = connection.createStatement().executeQuery("SELECT * FROM session");
        ArrayList<Session> sessionList = new ArrayList<>();
        while (rst.next()) {
            sessionList.add(new Session(rst.getString(1), rst.getString(2), rst.getString(3), rst.getString(4), rst.getString(5)));
        }
        return sessionList;
    }
}