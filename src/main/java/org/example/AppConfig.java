package org.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {


    @Bean("name")
    public String getName()
    {
        return "Pony";
    }

    @Bean("address")
    public String getAddress()
    {
        return "Wicklow";
    }

    @Bean
    public User getUsers()

    {
        return  new User(1,"alice","alice@gmail.com",true);
    }
}
