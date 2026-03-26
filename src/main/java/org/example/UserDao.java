package org.example;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserDao {
    List<User> users = new ArrayList<>();

    UserDao()
    {
        users.add(new User(1,"Alice","alice@gmail.com",true));
        users.add(new User(2,"Bob","bob@gmail.com",true));
        users.add(new User(3,"Dan","dan@gmail.com",false));
        users.add(new User(4,"Moni","moni@gmail.com",true));
    }

    List<User> getUsers()
    {
        return users;
    }
}
