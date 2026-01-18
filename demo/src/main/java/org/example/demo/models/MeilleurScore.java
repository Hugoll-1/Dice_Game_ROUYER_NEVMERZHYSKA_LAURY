package org.example.demo.models;

import org.example.demo.models.Entree;

public class MeilleurScore {

    private static MeilleurScore instance;

    private Entree meilleur;

    // Constructeur privé
    private MeilleurScore() {
        this.meilleur = null;
    }

    public static MeilleurScore getInstance() {
        if (instance == null) {
            instance = new MeilleurScore();
        }
        return instance;
    }

    public void ajouter(String nom, int score) {
        if (meilleur == null || score > meilleur.getScore()) {
            meilleur = new Entree(nom, score);
        }
    }

    public String afficher() {
        if (meilleur == null) {
            return "Aucun score enregistré";
        }
        return meilleur.getNom() + " : " + meilleur.getScore();
    }
}
