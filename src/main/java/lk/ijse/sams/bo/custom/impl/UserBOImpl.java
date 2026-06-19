package lk.ijse.sams.bo.custom.impl;

import lk.ijse.sams.bo.custom.UserBO;
import lk.ijse.sams.dao.custom.UserDAO;
import lk.ijse.sams.dao.custom.impl.UserDAOImpl;
import lk.ijse.sams.DTO.UserDTO;
import lk.ijse.sams.entity.User;
import java.sql.SQLException;

public class UserBOImpl implements UserBO {

    private final UserDAO userDAO = new UserDAOImpl();

    @Override
    public boolean registerUser(UserDTO dto) throws SQLException, ClassNotFoundException {
        return userDAO.add(new User(dto.getUsername(), dto.getPassword(), dto.getRole()));
    }

    @Override
    public UserDTO authenticateUser(String username, String password) throws SQLException, ClassNotFoundException {
        User user = userDAO.search(username);

        if (user != null && user.getPassword().equals(password)) {
            return new UserDTO(user.getUsername(), user.getPassword(), user.getRole());
        }
        return null;
    }
}