package lk.ijse.sams.bo.custom;

import lk.ijse.sams.DTO.SessionDTO;
import lk.ijse.sams.controller.SessionFormController;

import java.sql.SQLException;
import java.util.ArrayList;

public interface SessionBO {
    boolean saveSession(SessionDTO dto) throws SQLException, ClassNotFoundException;
    boolean updateSession(SessionDTO dto) throws SQLException, ClassNotFoundException;
    boolean deleteSession(String id) throws SQLException, ClassNotFoundException;
    ArrayList<SessionDTO> getAllSessions() throws SQLException, ClassNotFoundException;

    void saveSession(SessionFormController.SessionDTO sessionDTO);
}