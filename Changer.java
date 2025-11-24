package com.example.template;

import java.util.ArrayList;

public class Changer {
    private int x;
    private int y;
    private long startTime;
    private String direction;
    private String typeOfPiece;
    private boolean explode = false;

    public Changer(int x, int y, int[][] board, String direction, String typeOfPiece, Boolean explode){
        this.x =x;
        this.y = y;
        this.direction = direction;
        this.typeOfPiece = typeOfPiece;
        this.explode = explode;
        board[x][y]=5;
        startTime = System.nanoTime();
    }
    public void changeLocation(int[][] board){

//Make it move diagonally down and right no out of bounds error.
//        int prevx = x;
//        int prevy = y;
//        //fix out of bounds
//        int newx = x+1;
//        int newy = y+1;
//        if(newx < board[0].length && newx >-1 && newy < board.length && newy >-1){
//            x = newx;
//            y=newy;
//            board[x][y]=1;
//            board[prevx][prevy]=0;
//        }
        //make it move randomly
        int prevx = x;
        int prevy = y;
        //fix out of bounds
        int newx = x;
        int newy = y;

        if (direction.equals("Down")){
            newx = x+1;
        }else if (direction.equals("Up")){
            newx = x-1;
        }else if (direction.equals("Right")){
            newy = y+1;
        }else if (direction.equals("Left")){
            newy = y-1;
        }else if (direction.equals("Right-Down")){
            newx = x+1;
            newy = y+1;
        }else if (direction.equals("Left-Down")){
            newx = x+1;
            newy = y-1;
        }else if (direction.equals("Right-Up")){
            newy = y+1;
            newx = x-1;
        }else if (direction.equals("Left-Up")){
            newy = y-1;
            newx = x-1;
        }
        if(newx < board[0].length-1 && newx > 0 && newy < board.length-1 && newy > 0 && board[newx][newy] == 0){
            x = newx;
            y=newy;
            board[x][y]=5;
            board[prevx][prevy]=0;
        }else{
            explode = true;
        }
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public long getStartTime() {
        return startTime;
    }

    public void setStartTime() {
        this.startTime = System.nanoTime();
    }

    public void ability(String pieceColor, ArrayList<MoveBlue> moveBlues, ArrayList<MoveRed> moveReds, int[][]board){
        if (typeOfPiece.equals("Changer")){
            if (pieceColor.equals("Blue")) {
                for (int i = moveBlues.size() - 1; i >= 0; i--) {
                    if (x - 1 <= moveBlues.get(i).getX() && x + 1 >= moveBlues.get(i).getX() &&
                            y - 1 <= moveBlues.get(i).getY() && y + 1 >= moveBlues.get(i).getY() && board[moveBlues.get(i).getX()][moveBlues.get(i).getY()] !=4) {
                        board[moveBlues.get(i).getX()][moveBlues.get(i).getY()] = 2;
                        moveReds.add(new MoveRed(moveBlues.get(i).getX(), moveBlues.get(i).getY(),board, direction));
                        moveBlues.remove(i);
                        explode = true;

                    }
                }
            }else if (pieceColor.equals("Red")){
                for (int i = moveReds.size() - 1; i >= 0; i--) {
                    if (x - 1 <= moveReds.get(i).getX() && x + 1 >= moveReds.get(i).getX() &&
                            y - 1 <= moveReds.get(i).getY() && y + 1 >= moveReds.get(i).getY() && board[moveReds.get(i).getX()][moveReds.get(i).getY()] != 4) {
                        board[moveReds.get(i).getX()][moveReds.get(i).getY()] = 1;
                        moveBlues.add(new MoveBlue(moveReds.get(i).getX(), moveReds.get(i).getY(),board, direction));
                        moveReds.remove(i);
                        explode = true;
                    }
                }
            }
        }
    }

    public boolean isExplode(){
        return explode;
    }

    public String getTypeOfPiece() {
        return typeOfPiece;
    }
}
