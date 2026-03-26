package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AnnotationDrivenContextInvestigation {
    public static void main(String[] args) {
        System.out.println("Annotation Driven Example");
        ApplicationContext ctx = new AnnotationConfigApplicationContext("org.example");
        String name = ctx.getBean("name",String.class);
        System.out.println(name);

        String address = ctx.getBean("address",String.class);
        System.out.println(address);

        UserService userservice = ctx.getBean(UserService.class);
        System.out.println(userservice);
        for(User us: userservice.getUsers())
        {
            System.out.println(us);
        }

        UserDao userDao = ctx.getBean(UserDao.class);
    }
}
