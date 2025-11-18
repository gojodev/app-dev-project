package com.example.lab_4.controller;

import com.example.lab_4.dao.DaoInterface;
import com.example.lab_4.entities.Cartoon;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/cartoons")
public class WebController {

    private DaoInterface cartoonDao;



    @GetMapping
    public List<Cartoon> findAll() {
        return cartoonDao.findAll();
    }
}
