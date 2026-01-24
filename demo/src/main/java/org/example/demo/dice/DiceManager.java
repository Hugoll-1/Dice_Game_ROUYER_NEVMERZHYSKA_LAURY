package org.example.demo.dice;

import java.util.ArrayList;
import java.util.List;

public class DiceManager {
    private static DiceManager instance;
    private final List<DiceObserver> observers = new ArrayList<>();

    private DiceManager() {}

    public static DiceManager getInstance() {
        if (instance == null) {
            instance = new DiceManager();
        }
        return instance;
    }

    public void addObserver(DiceObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(DiceObserver observer) {
        observers.remove(observer);
    }

    public void rollDice(int numberOfDice) {
        int[] values = new int[numberOfDice];
        for (int i = 0; i < numberOfDice; i++) {
            values[i] = (int)(Math.random() * 6) + 1; // 1 à 6
        }
        notifyObservers(values);
    }

    private void notifyObservers(int[] values) {
        for (DiceObserver o : observers) {
            o.onDiceRolled(values);
        }
    }
}

