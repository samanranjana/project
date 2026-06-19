package lk.ijse.sams.dao.custom.impl;

import lk.ijse.sams.dao.custom.StudentDAO;
import lk.ijse.sams.db.DBConnection;
import lk.ijse.sams.entity.Student;
import java.sql.*;
import java.util.ArrayList;

public class StudentDAOImpl implements StudentDAO {

    @Override
    public boolean add(Student entity) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        PreparedStatement pstm = connection.prepareStatement(
                "INSERT INTO student VALUES(?, ?, ?, ?, ?)"
        );
        pstm.setString(1, entity.getRegNumber());
        pstm.setString(2, entity.getName());
        pstm.setString(3, entity.getEmail());
        pstm.setString(4, entity.getContactNo());
        pstm.setString(5, entity.getCourseId());
        return pstm.executeUpdate() > 0;
    }

    @Override
    public boolean update(Student entity) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        PreparedStatement pstm = connection.prepareStatement(
                "UPDATE student SET name=?, email=?, contact_no=?, course_id=? WHERE reg_number=?"
        );
        pstm.setString(1, entity.getName());
        pstm.setString(2, entity.getEmail());
        pstm.setString(3, entity.getContactNo());
        pstm.setString(4, entity.getCourseId());
        pstm.setString(5, entity.getRegNumber());
        return pstm.executeUpdate() > 0;
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        return connection.createStatement().executeUpdate(
                "DELETE FROM student WHERE reg_number='" + id + "'"
        ) > 0;
    }

    @Override
    public Student search(String id) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        ResultSet rst = connection.createStatement().executeQuery(
                "SELECT * FROM student WHERE reg_number='" + id + "'"
        );
        if (rst.next()) {
            return new Student(
                    rst.getString(1), rst.getString(2),
                    rst.getString(3), rst.getString(4), rst.getString(5)
            );
        }
        return null;
    }

    @Override
    public ArrayList<Student> getAll() throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().connectionGet();
        ResultSet rst = connection.createStatement().executeQuery("SELECT * FROM student");
        ArrayList<Student> studentList = new ArrayList<>();
        while (rst.next()) {
            studentList.add(new Student(
                    rst.getString(1), rst.getString(2),
                    rst.getString(3), rst.getString(4), rst.getString(5)
            ));
        }
        return studentList;
    }
}