package com.example.lab_4;

import com.example.lab_4.dao.DaoImpl;
import com.example.lab_4.service.ServiceImpl;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.data.crossstore.ChangeSetPersister;

@SpringBootApplication
public class Lab4Application {

    public static void main(String[] args) throws ChangeSetPersister.NotFoundException {
//        ApplicationContext applicationContext = SpringApplication.run(Config.class, args);
//        DaoImpl daoImpl = applicationContext.getBean(DaoImpl.class);
//        System.out.println(daoImpl.findById("Pac-Man"));

        ApplicationContext context =  SpringApplication.run(Lab4Application.class);
        DaoImpl daoImpl = context.getBean(DaoImpl.class);
        System.out.println(daoImpl.findById("Pac-Man"));
        System.out.println(daoImpl.findByYear(1983));

        ServiceImpl serviceImpl = context.getBean(ServiceImpl.class);
        System.out.println(serviceImpl.findAll());
        System.out.println(serviceImpl.findById("Pac-Man"));
        System.out.println(serviceImpl.findByYear(1983));
        System.out.println(serviceImpl.count());
        System.out.println(serviceImpl.deleteById("Pac-Man"));
        System.out.println(serviceImpl.addNewCartoon("GojoDev", 2025, "GojoDev Studios"));

    }


}
