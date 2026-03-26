package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserService {

    private final UserDao userDao;

    @Autowired
    public UserService(UserDao dao) {
        this.userDao = dao;
    }

    public List<User> getUsers() {
        return userDao.getUsers();
    }
}
