package com.example.lab_4.service;

import com.example.lab_4.entities.Cartoon;

import java.util.List;

public interface ServiceInterface {
    int count();

    List<Cartoon> findAll();

    List<Cartoon> findById(String id);

    int deleteById(String id);

    int addNewCartoon(String cartoon_name, int first_appearance_year, String studio_name);

    List<Cartoon> findByYear(int id);

}
