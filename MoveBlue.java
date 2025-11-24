package com.example.template;

public class MoveBlue {
    private int x;
    private int y;
    private long startTime;
    private String direction;
    private boolean stop;
    private String typeOfPiece;
    private boolean snakeActive;
    
    public MoveBlue(int x,int y, int[][] board, String direction){
        this.x =x;
        this.y = y;
        this.direction = direction;
        board[x][y]=1;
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
            board[x][y]=1;
            board[prevx][prevy]=0;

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

    
}
