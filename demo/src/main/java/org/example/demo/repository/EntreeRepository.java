package org.example.demo.repository;


import org.example.demo.models.Entree;

import java.util.List;

public interface EntreeRepository {

    void save(Entree entree);

    List<Entree> findAll();

    Entree findBest();
}

