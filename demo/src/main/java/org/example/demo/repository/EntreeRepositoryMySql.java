package org.example.demo.repository;

public class EntreeRepositoryMySql extends AbstractEntreeRepositoryJdbc {
    @Override
    protected String getTableName() {
        return "entree";
    }
}

