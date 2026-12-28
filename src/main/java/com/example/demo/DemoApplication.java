package com.example.demo;

import com.example.demo.bean.scope.prototype.service.ReportService;
import com.example.demo.bean.scope.singleton.service.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {
//        SpringApplication.run(DemoApplication.class, args);

        ApplicationContext context = SpringApplication.run(DemoApplication.class, args);

        System.out.println("Start singleton service");
        UserService user1 = context.getBean(UserService.class);
        UserService user2 = context.getBean(UserService.class);
        UserService user3 = context.getBean(UserService.class);

        System.out.println(user1 == user2);
        System.out.println(user2 == user3);
        System.out.println("Stop singleton service");

        System.out.println("Start prototype service");
        ReportService report1 = context.getBean(ReportService.class);
        ReportService report2 = context.getBean(ReportService.class);
        ReportService report3 = context.getBean(ReportService.class);

        System.out.println(report1 == report2);
        System.out.println(report2 == report3);
        System.out.println("Stop prototype service");
    }
}
