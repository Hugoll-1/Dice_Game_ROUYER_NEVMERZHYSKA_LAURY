package org.example.demo.models;

public class Entree {

    private String nom;
    private int score;

    public Entree(String nom, int score) {
        this.nom = nom;
        this.score = score;
    }

    public String getNom() {
        return nom;
    }

    public int getScore() {
        return score;
    }
}
