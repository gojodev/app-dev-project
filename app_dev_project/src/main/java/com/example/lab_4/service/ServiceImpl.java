package com.example.lab_4.service;

import com.example.lab_4.entities.Cartoon;
import lombok.AllArgsConstructor;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.management.openmbean.KeyAlreadyExistsException;
import java.util.List;

import static org.springframework.web.servlet.function.RequestPredicates.param;

@Repository
@AllArgsConstructor
public class ServiceImpl implements ServiceInterface {

    private JdbcClient jdbcClient;

    public int count() {
        String sql = "select count(*) from cartoons";

        return jdbcClient.sql(sql).query(Integer.class).single();
    }

    public List<Cartoon> findAll() {
        String sql = "select * from cartoons";
        return jdbcClient.sql(sql).query(Cartoon.class).list();

    }

    public List<Cartoon> findById(String id) {
        String sql = "select * from cartoons where cartoon_name = :id";
        return jdbcClient.sql(sql).param("id", id).query(Cartoon.class).list();
    }

    @Transactional
    public int deleteById(String id) {
        String sql = "DELETE from cartoons where cartoon_name = :id";
        int rowsAffected = jdbcClient.sql(sql)
                .param("id", id)
                .update();

        if (rowsAffected == 0) {
            throw new java.util.NoSuchElementException("Cartoon not found: " + id);
        }

        return rowsAffected;
    }

    @Transactional
    public int addNewCartoon(String cartoon_name, int first_appearance_year, String studio_name) {
        String sql = "INSERT INTO cartoons (cartoon_name, first_appearance_year, studio_name ) VALUES (:cartoon_name, :first_appearance_year, :studio_name) ";
        int affectedRows = jdbcClient.sql(sql).
                param("cartoon_name", cartoon_name)
                .param("first_appearance_year", first_appearance_year)
                .param("studio_name", studio_name)
                .update();

        System.out.println("Added cartoon: " + cartoon_name);

        if (affectedRows == 0) {
            throw new KeyAlreadyExistsException(cartoon_name + " already exists");
        }

        return affectedRows;
    }


    public List<Cartoon> findByYear(int year) {
        String sql = "select * from cartoons where first_appearance_year = :year";
        return jdbcClient.sql(sql).param("year", year).query(Cartoon.class).list();
    }
}
