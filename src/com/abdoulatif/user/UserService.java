package com.abdoulatif.user;

import java.util.UUID;

public class UserService {

    private final UserDao userDao;

    public UserService(UserDao userDao) {
        this.userDao = userDao;
    }

    public User[] getAllUsers() {
        return userDao.getAllUsers();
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
