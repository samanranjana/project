package lk.ijse.sams.dao.custom.impl;

import lk.ijse.sams.dao.custom.CourseDAO;
import lk.ijse.sams.db.DBConnection;
import lk.ijse.sams.entity.Course;
import java.sql.*;
import java.util.ArrayList;

public class CourseDAOImpl implements CourseDAO {

    @Override
    public boolean add(Course entity) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        PreparedStatement pstm = connection.prepareStatement("INSERT INTO course VALUES(?, ?, ?, ?)");
        pstm.setString(1, entity.getCourseId());
        pstm.setString(2, entity.getCourseName());
        pstm.setString(3, entity.getDuration());
        pstm.setDouble(4, entity.getFee());
        return pstm.executeUpdate() > 0;
    }

    @Override
    public boolean update(Course entity) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        PreparedStatement pstm = connection.prepareStatement("UPDATE course SET course_name=?, duration=?, fee=? WHERE course_id=?");
        pstm.setString(1, entity.getCourseName());
        pstm.setString(2, entity.getDuration());
        pstm.setDouble(3, entity.getFee());
        pstm.setString(4, entity.getCourseId());
        return pstm.executeUpdate() > 0;
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        return connection.createStatement().executeUpdate("DELETE FROM course WHERE course_id='" + id + "'") > 0;
    }

    @Override
    public Course search(String id) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        ResultSet rst = connection.createStatement().executeQuery("SELECT * FROM course WHERE course_id='" + id + "'");
        if (rst.next()) {
            return new Course(rst.getString(1), rst.getString(2), rst.getString(3), rst.getDouble(4));
        }
        return null;
    }

    @Override
    public ArrayList<Course> getAll() throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        ResultSet rst = connection.createStatement().executeQuery("SELECT * FROM course");
        ArrayList<Course> courseList = new ArrayList<>();
        while (rst.next()) {
            courseList.add(new Course(rst.getString(1), rst.getString(2), rst.getString(3), rst.getDouble(4)));
        }
        return courseList;
    }
}