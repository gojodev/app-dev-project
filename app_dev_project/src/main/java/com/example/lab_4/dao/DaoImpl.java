package com.example.lab_4.dao;

import com.example.lab_4.entities.Cartoon;
import lombok.AllArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@AllArgsConstructor
public class DaoImpl implements DaoInterface {
    private JdbcClient jdbcClient;

    public int count() {
        String sql = "select count(*) from cartoons";

        return jdbcClient.sql(sql).query(Integer.class).single();
    }

    public List<Cartoon> findAll() {
        String sql = "select * from cartoons";
        return jdbcClient.sql(sql).query(Cartoon.class).list();

    }

    public Optional<Cartoon> findById(String id) {
        String sql = "select * from cartoons where cartoon_name = :id";
        return jdbcClient.sql(sql).param("id", id).query( Cartoon.class ).optional();
    }

    public List<Cartoon> findByYear(int year) {
        String sql = "select * from cartoons where first_appearance_year = :year";
        return jdbcClient.sql(sql).param("year", year).query( Cartoon.class ).list();
    }


}
