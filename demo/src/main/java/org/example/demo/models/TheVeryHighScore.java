package org.example.demo.models;

public class TheVeryHighScore {

    private int score;
    private static TheVeryHighScore instance = null;

    private TheVeryHighScore(){
        this.score = 0;
    }

    public static TheVeryHighScore getInstance() {
        synchronized (TheVeryHighScore.class){
            if (instance == null) {
                instance = new TheVeryHighScore();
            }
        }
        return instance;
    }

    public int getPrivateData() {
        return score;
    }

    public void setPrivateData(int score) {
        this.score = score;
    }
}
