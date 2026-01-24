package org.example.demo.models;

import java.util.ArrayList;
import java.util.List;

public class Partie {

    private int numPartie;
    private int nbLancers;
    private int scoreTotal;
    private List<PartieObserver> observers = new ArrayList<>();

    public Partie(int numPartie) {
        this.numPartie = numPartie;
        this.nbLancers = 0;
        this.scoreTotal = 0;
    }

    public void addObserver(PartieObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(PartieObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers(int de1, int de2, int scoreTotal, int lancerNum) {
        for (PartieObserver observer : observers) {
            observer.onLancer(de1, de2, scoreTotal, lancerNum);
        }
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

            // Notifier les observateurs avec les valeurs actuelles
            notifyObservers(de.getValeur(), de2.getValeur(), this.scoreTotal, i + 1);

            // Garder l'affichage console pour debug si nécessaire
            System.out.println(de.getValeur());
            System.out.println(de2.getValeur());
            System.out.println("Score total: " + this.scoreTotal);
        }
        return scoreTotal;
    }
}
