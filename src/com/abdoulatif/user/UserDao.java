package com.abdoulatif.user;

import java.util.UUID;

public interface UserDao {

    public User[] getAllUsers();
    public User getUserById(UUID id);

}
