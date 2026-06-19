package lk.ijse.sams.dao.custom.impl;

import lk.ijse.sams.dao.custom.UserDAO;
import lk.ijse.sams.db.DBConnection;
import lk.ijse.sams.entity.User;
import java.sql.*;
import java.util.ArrayList;

public class UserDAOImpl implements UserDAO {

    @Override
    public boolean add(User entity) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        PreparedStatement pstm = connection.prepareStatement("INSERT INTO user VALUES(?, ?, ?)");
        pstm.setString(1, entity.getUsername());
        pstm.setString(2, entity.getPassword());
        pstm.setString(3, entity.getRole());
        return pstm.executeUpdate() > 0;
    }

    @Override
    public boolean update(User entity) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        PreparedStatement pstm = connection.prepareStatement("UPDATE user SET password=?, role=? WHERE username=?");
        pstm.setString(1, entity.getPassword());
        pstm.setString(2, entity.getRole());
        pstm.setString(3, entity.getUsername());
        return pstm.executeUpdate() > 0;
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        return connection.createStatement().executeUpdate("DELETE FROM user WHERE username='" + id + "'") > 0;
    }

    @Override
    public User search(String id) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        ResultSet rst = connection.createStatement().executeQuery("SELECT * FROM user WHERE username='" + id + "'");
        if (rst.next()) {
            return new User(rst.getString(1), rst.getString(2), rst.getString(3));
        }
        return null;
    }

    @Override
    public ArrayList<User> getAll() throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        ResultSet rst = connection.createStatement().executeQuery("SELECT * FROM user");
        ArrayList<User> userList = new ArrayList<>();
        while (rst.next()) {
            userList.add(new User(rst.getString(1), rst.getString(2), rst.getString(3)));
        }
        return userList;
    }
}