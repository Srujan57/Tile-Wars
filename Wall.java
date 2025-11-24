package com.example.template;

public class Wall {
    private int x;
    private int y;
    private int whatPiece;
    public Wall(int x, int y, int whatPiece){
        this.x = x;
        this.y = y;
        this.whatPiece = whatPiece;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWhatPiece() {
        return whatPiece;
    }
}
