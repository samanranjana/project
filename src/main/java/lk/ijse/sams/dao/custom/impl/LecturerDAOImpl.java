package lk.ijse.sams.dao.custom.impl;

import lk.ijse.sams.dao.custom.LecturerDAO;
import lk.ijse.sams.db.DBConnection;
import lk.ijse.sams.entity.Lecturer;
import java.sql.*;
import java.util.ArrayList;

public class LecturerDAOImpl implements LecturerDAO {

    @Override
    public boolean add(Lecturer entity) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        PreparedStatement pstm = connection.prepareStatement("INSERT INTO lecturer VALUES(?, ?, ?, ?)");
        pstm.setString(1, entity.getLecturerId());
        pstm.setString(2, entity.getName());
        pstm.setString(3, entity.getEmail());
        pstm.setString(4, entity.getContactNo());
        return pstm.executeUpdate() > 0;
    }

    @Override
    public boolean update(Lecturer entity) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        PreparedStatement pstm = connection.prepareStatement("UPDATE lecturer SET name=?, email=?, contact_no=? WHERE lecturer_id=?");
        pstm.setString(1, entity.getName());
        pstm.setString(2, entity.getEmail());
        pstm.setString(3, entity.getContactNo());
        pstm.setString(4, entity.getLecturerId());
        return pstm.executeUpdate() > 0;
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        return connection.createStatement().executeUpdate("DELETE FROM lecturer WHERE lecturer_id='" + id + "'") > 0;
    }

    @Override
    public Lecturer search(String id) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        ResultSet rst = connection.createStatement().executeQuery("SELECT * FROM lecturer WHERE lecturer_id='" + id + "'");
        if (rst.next()) {
            return new Lecturer(rst.getString(1), rst.getString(2), rst.getString(3), rst.getString(4));
        }
        return null;
    }

    @Override
    public ArrayList<Lecturer> getAll() throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        ResultSet rst = connection.createStatement().executeQuery("SELECT * FROM lecturer");
        ArrayList<Lecturer> lecturerList = new ArrayList<>();
        while (rst.next()) {
            lecturerList.add(new Lecturer(rst.getString(1), rst.getString(2), rst.getString(3), rst.getString(4)));
        }
        return lecturerList;
    }
}