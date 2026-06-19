package lk.ijse.sams.bo.custom;

import lk.ijse.sams.DTO.UserDTO;
import java.sql.SQLException;

public interface UserBO {
    boolean registerUser(UserDTO dto) throws SQLException, ClassNotFoundException;
    UserDTO authenticateUser(String username, String password) throws SQLException, ClassNotFoundException;
}