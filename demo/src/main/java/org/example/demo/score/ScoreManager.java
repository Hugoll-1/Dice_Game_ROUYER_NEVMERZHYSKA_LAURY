package org.example.demo.score;

import org.example.demo.models.Entree;
import org.example.demo.repository.DatabaseManager;
import org.example.demo.repository.EntreeRepository;

import java.util.ArrayList;
import java.util.List;

public class ScoreManager {

    private static ScoreManager instance;

    private final List<ScoreObserver> observers = new ArrayList<>();

    private ScoreManager() {}

    public static ScoreManager getInstance() {
        if (instance == null) {
            instance = new ScoreManager();
        }
        return instance;
    }

    public void addObserver(ScoreObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(ScoreObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        observers.forEach(ScoreObserver::onScoresChanged);
    }

    public void saveScore(Entree entree) {
        DatabaseManager.getInstance()
                .getRepository()
                .save(entree);

        EntreeRepository repo = DatabaseManager.getInstance().getRepository();
        System.out.println(
                "[DB] Insertion dans : " + repo.getClass().getSimpleName()
        );

        notifyObservers(); // 🔥 clé
    }

    public List<Entree> getScores() {
        return DatabaseManager.getInstance()
                .getRepository()
                .findAll();
    }

    public Entree getBestScore() {
        return DatabaseManager.getInstance()
                .getRepository()
                .findBest();
    }

    public void reloadScores() {
        notifyObservers();
    }

}

