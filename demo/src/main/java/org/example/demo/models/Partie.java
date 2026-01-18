package org.example.demo.models;

public class Partie {

    private int numPartie;
    private int nbLancers;
    private int scoreTotal;

    public Partie(int numPartie) {
        this.numPartie = numPartie;
        this.nbLancers = 0;
        this.scoreTotal = 0;
    }

    public int start() {
        this.scoreTotal = 0;
        De de = new De(1);
        De de2 = new De(2);
        for (int i = 0; i < 10; i++) {
            int resD1 = de.lancer();
            int resD2 = de2.lancer();
            if (resD1 + resD2 == 7) {
                this.scoreTotal += 10;
            }
            System.out.println(de.getValeur());
            System.out.println(de2.getValeur());
            System.out.println("Score total: " + this.scoreTotal);
        }
        return scoreTotal;
    }
}
