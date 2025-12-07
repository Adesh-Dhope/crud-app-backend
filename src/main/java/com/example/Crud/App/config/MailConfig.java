package com.example.Crud.App.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

import java.util.Properties;

@Configuration
public class MailConfig {
//This tells Spring:
//"Hey, this class contains configuration settings."
//Beans defined here will be available throughout the application.

    @Bean
    public JavaMailSender javaMailSender() {
//@Bean tells Spring:
//"Create this object once and put it in the Spring container."
//Any class that needs JavaMailSender will get this same configured instance.

        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
//        JavaMailSenderImpl is the actual implementation used to send emails.
        mailSender.setHost("smtp.gmail.com");
        mailSender.setPort(587);

        mailSender.setUsername("your-email@gmail.com");
        mailSender.setPassword("your-app-password");

        Properties props = mailSender.getJavaMailProperties();
        props.put("mail.smtp.auth", true);
        props.put("mail.smtp.starttls.enable", true);

        return mailSender;
    }
}

//✅ 1. You created a Bean
//@Bean
//public JavaMailSender javaMailSender() {
//    ...
//    return mailSender;
//}
//
//This tells Spring:
//“Hey Spring, create an object of JavaMailSender and store it in the Spring container.”
//This object becomes a Spring Bean.

//✅ 2. You injected that Bean using @Autowired
//@Autowired
//private JavaMailSender mailSender;
//This tells Spring:
//“Give me the JavaMailSender object which you already created in MailConfig.”
//And Spring automatically provides it.

//⭐ So YES — It IS Dependency Injection
//Because Spring automatically inserts (injects) the required object instead of you manually creating it using:
//new JavaMailSenderImpl()

//@Autowired + Bean = DI
//@Bean JavaMailSender() : Creates the object once
//Spring container	: Stores the bean
//@Autowired private JavaMailSender mailSender; : Spring injects the existing bean into this class