package lk.ijse.sams.bo.custom.impl;

import lk.ijse.sams.bo.custom.LecturerBO;
import lk.ijse.sams.dao.custom.LecturerDAO;
import lk.ijse.sams.dao.custom.impl.LecturerDAOImpl;
import lk.ijse.sams.DTO.LecturerDTO;
import lk.ijse.sams.entity.Lecturer;
import java.sql.SQLException;
import java.util.ArrayList;

public class LecturerBOImpl implements LecturerBO {

    private final LecturerDAO lecturerDAO = new LecturerDAOImpl();

    @Override
    public boolean saveLecturer(LecturerDTO dto) throws SQLException, ClassNotFoundException {
        return lecturerDAO.add(new Lecturer(dto.getLecturerId(), dto.getName(), dto.getEmail(), dto.getContactNo()));
    }

    @Override
    public boolean updateLecturer(LecturerDTO dto) throws SQLException, ClassNotFoundException {
        return lecturerDAO.update(new Lecturer(dto.getLecturerId(), dto.getName(), dto.getEmail(), dto.getContactNo()));
    }

    @Override
    public boolean deleteLecturer(String id) throws SQLException, ClassNotFoundException {
        return lecturerDAO.delete(id);
    }

    @Override
    public ArrayList<LecturerDTO> getAllLecturers() throws SQLException, ClassNotFoundException {
        ArrayList<Lecturer> allEntities = lecturerDAO.getAll();
        ArrayList<LecturerDTO> allDTOs = new ArrayList<>();
        for (Lecturer l : allEntities) {
            allDTOs.add(new LecturerDTO(l.getLecturerId(), l.getName(), l.getEmail(), l.getContactNo()));
        }
        return allDTOs;
    }
}