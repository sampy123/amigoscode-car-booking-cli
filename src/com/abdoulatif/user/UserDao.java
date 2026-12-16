package com.abdoulatif.user;

import java.util.List;
import java.util.UUID;

public interface UserDao {

    public List<User> getUsers();
    public User findUserById(UUID id);

}
