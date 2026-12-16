package com.abdoulatif.user;

import java.util.*;

public class UserArrayDataAccessService implements UserDao {

    private static final List<User> users = new ArrayList<>();

    static {

        users.add(new User(UUID.fromString("8ca51d2b-aaaf-4bf2-834a-e02964e10fc3"), "James"));
        users.add(new User(UUID.fromString("b10d126a-3608-4980-9f9c-aa179f5cebc3"), "Jamila"));
        users.add(new User(UUID.randomUUID(), "Sampy"));
        users.add(new User(UUID.randomUUID(), "Steph"));

    }

    @Override
    public List<User> getUsers() {
        return new ArrayList<>(users);
    }

    @Override
    public User findUserById(UUID id) {

        for (User user : users) {
            if(user != null && Objects.equals(id, user.getId())) {
                return user;
            }
        }

        return null;
    }
}
