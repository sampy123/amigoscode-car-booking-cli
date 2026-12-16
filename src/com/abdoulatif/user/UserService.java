package com.abdoulatif.user;

import java.util.List;
import java.util.UUID;

public class UserService {

    private final UserDao userDao;

    public UserService(UserDao userDao) {
        this.userDao = userDao;
    }

    public List<User> getAllUsers() {
        return userDao.getUsers();
    }

    public User getUserById(UUID id) {
        for (User user : getAllUsers()) {
            if(user != null && id.equals(user.getId())) {
                return user;
            }
        }
        return null;
    }

}
