package lk.ijse.sams.bo.custom.impl;

import lk.ijse.sams.bo.custom.CourseBO;
import lk.ijse.sams.dao.custom.CourseDAO;
import lk.ijse.sams.dao.custom.impl.CourseDAOImpl;
import lk.ijse.sams.DTO.CourseDTO;
import lk.ijse.sams.entity.Course;
import java.sql.SQLException;
import java.util.ArrayList;

public class CourseBOImpl implements CourseBO {

    private final CourseDAO courseDAO = new CourseDAOImpl();

    @Override
    public boolean saveCourse(CourseDTO dto) throws SQLException, ClassNotFoundException {
        return courseDAO.add(new Course(dto.getCourseId(), dto.getCourseName(), dto.getDuration(), dto.getFee()));
    }

    @Override
    public boolean updateCourse(CourseDTO dto) throws SQLException, ClassNotFoundException {
        return courseDAO.update(new Course(dto.getCourseId(), dto.getCourseName(), dto.getDuration(), dto.getFee()));
    }

    @Override
    public boolean deleteCourse(String id) throws SQLException, ClassNotFoundException {
        return courseDAO.delete(id);
    }

    @Override
    public ArrayList<CourseDTO> getAllCourses() throws SQLException, ClassNotFoundException {
        ArrayList<Course> allEntities = courseDAO.getAll();
        ArrayList<CourseDTO> allDTOs = new ArrayList<>();
        for (Course c : allEntities) {
            allDTOs.add(new CourseDTO(c.getCourseId(), c.getCourseName(), c.getDuration(), c.getFee()));
        }
        return allDTOs;
    }
}