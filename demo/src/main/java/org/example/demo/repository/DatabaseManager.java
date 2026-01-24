package org.example.demo.repository;

public class DatabaseManager {

    private static DatabaseManager instance;
    private EntreeRepository repository;
    private DatabaseType currentType;

    private DatabaseManager() {
        setDatabase(DatabaseType.POSTGRES); // défaut
    }

    public static synchronized DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    public void setDatabase(DatabaseType type) {
        this.currentType = type;

        switch (type) {
            case POSTGRES -> repository = new EntreeRepositoryPostgres();
            case MYSQL    -> repository = new EntreeRepositoryMySql();
            case SQLITE   -> repository = new EntreeRepositorySqlite();
            case MONGO    -> repository = new EntreeRepositoryMongo();
        }

        System.out.println("[DB SWITCH] -> " + type);
    }

    public EntreeRepository getRepository() {
        return repository;
    }

    public DatabaseType getCurrentType() {
        return currentType;
    }
}



