package org.example;

public class NoSpringInvestigation {

    public static void main(String[] args) {
        System.out.println(" No Spring Investigation");
       UserDao dao = new UserDao();
        UserService userservice = new UserService(dao);
        System.out.println(userservice);
        for(User us: userservice.getUsers())
        {
            System.out.println(us);
        }
    }
}
