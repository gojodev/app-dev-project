package com.example.lab_4;

import com.example.lab_4.dao.DaoImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

@SpringBootTest(classes = Lab4Application.class)
public class testCount {
    @Autowired
    private DaoImpl daoImpl;
    @Autowired
    private JdbcClient jdbcClient;

    @Test
    public void count(){
        Assertions.assertEquals(10,daoImpl.count());
    }

//    @Test
//    public void findById(String id) {
//        String sql = "select * from cartoons where cartton_id = :id";
//        System.out.println(jdbcClient.sql(sql).param("id", id).query( Cartoon.class ).optional());
//    }
}
