package org.example.demo.repository;

public class EntreeRepositoryPostgres extends AbstractEntreeRepositoryJdbc {
    @Override
    protected String getTableName() {
        return "entree";
    }
}

