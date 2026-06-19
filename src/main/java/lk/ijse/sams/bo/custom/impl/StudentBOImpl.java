package lk.ijse.sams.bo.custom.impl;

import lk.ijse.sams.bo.custom.StudentBO;
import lk.ijse.sams.dao.custom.StudentDAO;
import lk.ijse.sams.dao.custom.impl.StudentDAOImpl;
import lk.ijse.sams.DTO.StudentDTO;
import lk.ijse.sams.entity.Student;
import java.sql.SQLException;
import java.util.ArrayList;

public class StudentBOImpl implements StudentBO {

    private final StudentDAO studentDAO = new StudentDAOImpl();

    @Override
    public boolean saveStudent(StudentDTO dto) throws SQLException, ClassNotFoundException {
        return studentDAO.add(new Student(
                dto.getRegNumber(), dto.getName(), dto.getEmail(), dto.getContactNo(), dto.getCourseId()
        ));
    }

    @Override
    public boolean updateStudent(StudentDTO dto) throws SQLException, ClassNotFoundException {
        return studentDAO.update(new Student(
                dto.getRegNumber(), dto.getName(), dto.getEmail(), dto.getContactNo(), dto.getCourseId()
        ));
    }

    @Override
    public boolean deleteStudent(String id) throws SQLException, ClassNotFoundException {
        return studentDAO.delete(id);
    }

    @Override
    public ArrayList<StudentDTO> getAllStudents() throws SQLException, ClassNotFoundException {
        ArrayList<Student> allEntities = studentDAO.getAll();
        ArrayList<StudentDTO> allDTOs = new ArrayList<>();
        for (Student s : allEntities) {
            allDTOs.add(new StudentDTO(
                    s.getRegNumber(), s.getName(), s.getEmail(), s.getContactNo(), s.getCourseId()
            ));
        }
        return allDTOs;
    }
}