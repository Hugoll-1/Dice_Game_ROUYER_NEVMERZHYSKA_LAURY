package org.example.demo.repository;

public class RepositoryFactory {

    public static EntreeRepository create(DatabaseType type) {

        return switch (type) {
            case POSTGRES -> new EntreeRepositoryPostgres();
            case MYSQL    -> new EntreeRepositoryMySql();
            case SQLITE   -> new EntreeRepositorySqlite();
            case MONGO    -> new EntreeRepositoryMongo();
            default -> throw new IllegalArgumentException("DB_TYPE inconnu");
        };
    }
}

