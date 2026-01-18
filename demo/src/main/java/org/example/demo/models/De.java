package org.example.demo.models;

public class De {

    private int numDe;
    private int valeur;

    public De(int numDe) {
        this.numDe = numDe;
    }

    public int lancer() {
        this.valeur = (int)(Math.random() * 6) + 1;
        return this.valeur;
    }

    public int getValeur() {
        return valeur;
    }

    public int getNumDe() {
        return numDe;
    }

    public int getValeurFace() {
        return valeur;
    }
}
