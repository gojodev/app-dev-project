package com.example.lab_4.dao;

import com.example.lab_4.entities.Cartoon;

import java.util.List;
import java.util.Optional;

public interface DaoInterface {
    int count();

    List<Cartoon> findAll();
}
