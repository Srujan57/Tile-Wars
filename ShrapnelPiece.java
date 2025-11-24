package com.example.template;

import java.util.ArrayList;

public class ShrapnelPiece {
    private int x;
    private int y;
    private long startTime;
    private String direction;
    private String typeOfPiece;
    private boolean explode = false;
    private ArrayList<String> possibleDirections = new ArrayList<>();

    public ShrapnelPiece(int x, int y, int[][] board, String direction, String typeOfPiece, Boolean explode){
        this.x =x;
        this.y = y;
        this.direction = direction;
        this.typeOfPiece = typeOfPiece;
        this.explode = explode;
        board[x][y]=7;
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
            board[x][y]=7;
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

    public void ability(int[][]board, ArrayList<Wall> wallPieces){
        if (typeOfPiece.equals("Shrapnel Piece")){
            if (!wallPieces.isEmpty()){
                for (int i = wallPieces.size() - 1; i >= 0; i--) {
                    if (x - 1 <= wallPieces.get(i).getX() && x + 1 >= wallPieces.get(i).getX() &&
                            y - 1 <= wallPieces.get(i).getY() && y + 1 >= wallPieces.get(i).getY()) {
                        board[wallPieces.get(i).getX()][wallPieces.get(i).getY()] = wallPieces.get(i).getWhatPiece();
                        wallPieces.remove(i);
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

    public  ArrayList<String> findPossibleDirections(int row, int col, int[][] board){
        possibleDirections.clear();
        if (board[row -1][col] == 0 && row -1 > 0){
            possibleDirections.add("Up");
        }

        if (board[row +1][col] == 0 && row + 1 <  board.length - 1){
            possibleDirections.add("Down");
        }

        if (board[row][col -1] == 0 && col -1 > 0){
            possibleDirections.add("Left");
        }

        if (board[row][col +1] == 0 && col + 1 < board[0].length - 1){
            possibleDirections.add("Right");
        }

        if (board[row + 1][col + 1] == 0 && row + 1 < board.length - 1 && col + 1 < board[0].length - 1){
            possibleDirections.add("Right-Down");
        }

        if (board[row - 1][col - 1] == 0 && row - 1 > 0 && col -1 > 0){
            possibleDirections.add("Left-Up");
        }

        if (board[row + 1][col - 1] == 0 && row + 1 <  board.length - 1 && col -1 > 0){
            possibleDirections.add("Left-Down");
        }

        if (board[row-1][col + 1] == 0 && col + 1 < board[0].length - 1 && row -1 > 0){
            possibleDirections.add("Right-Up");
        }

        return possibleDirections;


    }

    public ArrayList<String> getPossibleDirections() {
        return possibleDirections;
    }
}
