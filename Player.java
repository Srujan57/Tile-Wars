package com.example.template;

import javafx.scene.image.Image;

public class Player {
    private int whichPlayer;
    Image whichColor;
    private int score;
    private int currency;



    public Player(int whichPlayer, Image whichColor, int currency, int score){
        this.whichPlayer = whichPlayer;
        this.whichColor = whichColor;
        this.currency = currency;
        this.score = score;

    }

    public int getWhichPlayer(){
        return whichPlayer;
    }

    public Image getWhichColor(){
        return whichColor;
    }

    public void incrementScore(){
        score ++;
    }

    public int getCurrency(){
        return currency;
    }

    public int getScore(){
        return score;
    }

    public void subtractCurrency(int amt){
        currency -= amt;
    }

    public void resetScore(){
        score = 0;
    }


}
