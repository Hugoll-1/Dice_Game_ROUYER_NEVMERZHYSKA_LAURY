package org.example.demo.repository;

public class RepositoryFactory {

    public static EntreeRepository create() {
        String type = System.getenv("DB_TYPE");

        return switch (type) {
            case "postgres" -> new EntreeRepositoryPostgres();
            case "mysql" -> new EntreeRepositoryMySql();
            case "sqlite" -> new EntreeRepositorySqlite();
            case "mongo" -> new EntreeRepositoryMongo();
            default -> throw new IllegalArgumentException("DB_TYPE inconnu");
        };
    }
}

