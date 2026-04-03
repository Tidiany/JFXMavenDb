package com.tidiany.jfxmavendb.service;

import com.tidiany.jfxmavendb.dao.UserDao;
import com.tidiany.jfxmavendb.model.User;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.SQLException;
import java.util.Optional;

public class AuthService {
    private final UserDao userDao = new UserDao();

    public boolean login(String username, String password) {
        try {
//            Optional<User> userOpt = userDao.findByUsername(username);
            Optional<User> userOpt = userDao.findByUsernameAndPassword(username, password);
            if (userOpt.isPresent()) {
                User user = userOpt.get();
//                if (BCrypt.checkpw(password, user.passwordHash())) {
                SessionManager.getInstance().setCurrentUser(user);
                return true;
//                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
