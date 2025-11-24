package com.example.template;

import javafx.animation.AnimationTimer;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;

public class HelloController {

    @FXML
    public TextField txtInput;
    @FXML
    public Label lblDisplay;
    public GridPane gdpPlay;
    public Button btnBuy;
    public ListView lstItems;
    public Label lblCurrency1;
    public Label lblCurrency2;
    public Label lblScore1;
    public Label lblScore2;
    public Label lblTurn;
    private Button[][] boardButton = new Button[10][10];
    private int[][] board = new int[10][10];
    private ArrayList<MoveBlue> moveBlues = new ArrayList<>();
    private ArrayList<MoveRed> moveReds = new ArrayList<>();
    private ArrayList<BombPiece> bombPieces = new ArrayList<>();
    private ArrayList<Changer> changerPieces = new ArrayList<>();
    private ArrayList<Wall> wallPieces = new ArrayList<>();
    private ArrayList<Trailer> trailerPieces = new ArrayList<>();
    private ArrayList<ShrapnelPiece> shrapnelPieces = new ArrayList<>();
    private boolean explode = false;
    private boolean snakeActive = false;
    private ArrayList<String> items = new ArrayList<>();
    private boolean done = false;
    private boolean changerActive = false;
    private String[] listOfDirections= {"Right", "Left", "Up", "Down", "Right-Up", "Right-Down", "Left-Up", "Left-Down"};

    private String direction;
    private boolean canAdd = false;
    private ArrayList<Player> players = new ArrayList<>();
    private int whichPlayer = (int) Math.floor(Math.random());
    private boolean addBomb = false;
    private String typeOfPiece = "Standard";
    private String oppPieceColor;
    private int numTurns = 0;
    private boolean wallActive = false;
    private boolean stopBlue = false;
    private boolean stopRed = false;
    private int row;
    private int col;
    private boolean stopSnake;
    private boolean colorBomb = false;
    private boolean shrapnelActive = false;
    private boolean trailerActive = false;
    Image blueCircle, redCircle, bombPiece, changerPiece, trailerPiece, shrapnelPiece;
    FileInputStream blueCirclePath, redCirclePath, bombPiecePath, changerPath, trailerPath, shrapnelPath;



    public void initialize() {
        try{
            blueCirclePath = new FileInputStream("src/main/resources/pics/blueCircle.png");
            blueCircle = new Image(blueCirclePath);
            redCirclePath = new FileInputStream("src/main/resources/pics/redCircle.png");
            redCircle = new Image(redCirclePath);

            bombPiecePath = new FileInputStream("src/main/resources/pics/bombPieceActual.png");
            bombPiece = new Image(bombPiecePath);

            changerPath = new FileInputStream("src/main/resources/pics/changer.png");
            changerPiece = new Image(changerPath);

            trailerPath = new FileInputStream("src/main/resources/pics/Trailer.png");
            trailerPiece = new Image(trailerPath);

            shrapnelPath = new FileInputStream("src/main/resources/pics/shrapnel.png");
            shrapnelPiece = new Image(shrapnelPath);


        }catch(FileNotFoundException e){
            e.printStackTrace();
        }

        players.add(new Player(whichPlayer, blueCircle, 100,0));
        players.add(new Player(whichPlayer, redCircle, 100,0));
        lblCurrency1.setText("Player 1: " + players.get(0).getCurrency());
        lblCurrency2.setText("Player 2: " + players.get(1).getCurrency());
        lblScore1.setText("Player 1 Score: " + players.get(0).getScore());
        lblScore2.setText("Player 2 Score: " + players.get(1).getScore());
        if (whichPlayer%2 == 0){
            lblTurn.setText("Player 1's Turn");
        }else {
            lblTurn.setText("Player 2's Turn");
        }

        items.add("Bomb, $50");
        items.add("Wall, $50");
        items.add("Changer, $50");
        items.add("Color Bomb, $50");
        items.add("Shrapnel Piece, $50");
        items.add("Snake, $50");
        for (String item : items){
            lstItems.getItems().add(item);
        }



        for (int i = 0; i < boardButton.length; i++) {
            for (int j = 0; j < boardButton[0].length; j++) {
                boardButton[i][j] = new Button();
                boardButton[i][j].setPrefHeight(30);
                boardButton[i][j].setPrefWidth(45);


                if (i == 0 || j == 0 || i == boardButton.length - 1 || j == boardButton.length - 1){
                    boardButton[i][j].setStyle("-fx-background-color: #00FFFF; ");
                }else {
                    boardButton[i][j].setDisable(true);
                }
                gdpPlay.setGridLinesVisible(true);
                

                ImageView g = new ImageView();
                g.setFitHeight(30);
                g.setPreserveRatio(true);
                boardButton[i][j].setGraphic(g);
                gdpPlay.add(boardButton[i][j],j,i);
            }
        }




        EventHandler<ActionEvent> z = new EventHandler<>() {
            @Override
            public void handle(ActionEvent event) {
                if (!done){
                    if (whichPlayer%2 == 0){
                        lblTurn.setText("Player 1's Turn");
                    }else {
                        lblTurn.setText("Player 2's Turn");
                    }
                    row = GridPane.getRowIndex(((Button) event.getSource()));
                    col = GridPane.getColumnIndex(((Button) event.getSource()));

                    if (row == 0 && col == 0){
                        direction = "Right-Down";
                        if (board[row + 1][col + 1] == 0){
                            canAdd = true;
                        }
                    }else if (row == boardButton.length - 1 && col == 0){
                        direction = "Right-Up";
                        if (board[row - 1][col+ 1] == 0){
                            canAdd = true;
                        }

                    }else if (row == 0 && col == boardButton.length - 1){
                        direction = "Left-Down";
                        if (board[row + 1][col - 1] == 0){
                            canAdd = true;
                        }

                    }else if (row == boardButton.length - 1 && col == boardButton.length - 1){
                        direction = "Left-Up";
                        if (board[row - 1][col - 1] == 0){
                            canAdd = true;
                        }

                    }else if (row == 0){
                        direction = "Down";
                        if (board[row + 1][col] == 0){
                            canAdd = true;
                        }

                    }else if (row == boardButton.length -1){
                        direction = "Up";
                        if (board[boardButton.length -2][col] == 0){
                            canAdd = true;
                        }
                    }else if (col == 0){
                        direction = "Right";
                        if (board[row][col + 1] == 0){
                            canAdd = true;
                        }
                    }else if (col == boardButton.length -1){
                        direction = "Left";
                        if (board[row][boardButton.length -2] == 0){
                            canAdd = true;
                        }
                    }
                    if (canAdd && whichPlayer%2 == 0){
                        oppPieceColor = "Red";
                        if (addBomb){
                            bombPieces.add(new BombPiece(row,col,board,direction,typeOfPiece, explode));
                        }else if (changerActive){
                            changerPieces.add(new Changer(row,col,board,direction,typeOfPiece,explode));
                        }else if (shrapnelActive){
                            shrapnelPieces.add(new ShrapnelPiece(row,col,board,direction,typeOfPiece,explode));
                        }else if (trailerActive){
                            trailerPieces.add(new Trailer(row,col,board,direction,typeOfPiece,explode));
                        }else {
                            moveBlues.add(new MoveBlue(row,col,board,direction));
                        }
                        canAdd = false;
                    }else if (canAdd && whichPlayer%2 != 0){
                        oppPieceColor = "Blue";

                        if (addBomb){
                            bombPieces.add(new BombPiece(row,col,board,direction,typeOfPiece, explode));
                        }else if (shrapnelActive){
                            shrapnelPieces.add(new ShrapnelPiece(row,col,board,direction,typeOfPiece,explode));
                        }else if (trailerActive){
                            trailerPieces.add(new Trailer(row,col,board,direction,typeOfPiece,explode));
                        }else if (changerActive){
                            changerPieces.add(new Changer(row,col,board,direction,typeOfPiece,explode));
                        }else {
                            moveReds.add(new MoveRed(row,col,board,direction));
                        }

                        canAdd = false;
                    }
                    findTotalScore();
                    lblScore1.setText("Player 1 Score: " + players.get(0).getScore());
                    lblScore2.setText("Player 2 Score: " + players.get(1).getScore());
                    whichPlayer++;
                    if (whichPlayer%2 == 0){
                        lblTurn.setText("Player 1's Turn");
                    }else {
                        lblTurn.setText("Player 2's Turn");
                    }

                    if (wallActive){
                        wallPieces.add(new Wall(row,col,board[row][col]));
                        board[row][col] = 4;
                        for (int i = 0; i < boardButton.length; i++){
                            for (int j = 0; j < boardButton[0].length; j++){
                                if (i == 0 || j == 0 || i == boardButton.length - 1 || j == boardButton.length - 1){
                                    boardButton[i][j].setStyle("-fx-background-color: #00FFFF; ");
                                    boardButton[i][j].setDisable(false);
                                }else {
                                    boardButton[i][j].setDisable(true);
                                }
                            }
                        }
                        wallActive = false;


                    }




                    numTurns++;
                }



                new AnimationTimer(){

                    @Override
                    public void handle(long now) {
                        if(!moveBlues.isEmpty() && !addBomb && !colorBomb && !shrapnelActive){
                            for (int i = 0; i < moveBlues.size(); i++) {
                                if(now - moveBlues.get(i).getStartTime()>200000000.0){
                                    moveBlues.get(i).changeLocation(board);
                                    moveBlues.get(i).setStartTime();
                                }
                            }

                        }

                        if(!moveReds.isEmpty() && !addBomb && !colorBomb && !shrapnelActive){
                            for (int i = 0; i < moveReds.size(); i++) {
                                if(now - moveReds.get(i).getStartTime()>200000000.0){
                                    moveReds.get(i).changeLocation(board);
                                    moveReds.get(i).setStartTime();
                                }
                            }

                        }

                        if (addBomb){
                            if (!bombPieces.isEmpty()){
                                for (int i = bombPieces.size() - 1; i >= 0 ; i--) {
                                    if(now - bombPieces.get(i).getStartTime()>200000000.0){
                                        bombPieces.get(i).ability(oppPieceColor,moveBlues,moveReds,board);


                                        if (bombPieces.get(i).isExplode()){
                                            board[bombPieces.get(i).getX()][bombPieces.get(i).getY()] = 0;
                                            System.out.println("Explode");
                                            bombPieces.remove(i);
                                            addBomb = false;
                                            updateScreen();
                                            findTotalScore();
                                            lblScore1.setText("Player 1 Score: " + players.get(0).getScore());
                                            lblScore2.setText("Player 2 Score: " + players.get(1).getScore());

                                        }else {
                                            bombPieces.get(i).changeLocation(board);
                                            bombPieces.get(i).setStartTime();
                                        }

                                    }
                                }

                            }
                        }

                        if (trailerActive){
                            if (!trailerPieces.isEmpty()){
                                for (int i = trailerPieces.size() - 1; i >= 0 ; i--) {
                                    if(now - trailerPieces.get(i).getStartTime()>200000000.0){
                                        if (trailerPieces.get(i).isExplode()){
                                            board[trailerPieces.get(i).getX()][trailerPieces.get(i).getY()] = 0;
                                            System.out.println("Explode");
                                            trailerPieces.remove(i);
                                            trailerActive = false;
                                            updateScreen();
                                            findTotalScore();
                                            lblScore1.setText("Player 1 Score: " + players.get(0).getScore());
                                            lblScore2.setText("Player 2 Score: " + players.get(1).getScore());

                                        }else {
                                            trailerPieces.get(i).changeLocation(board,oppPieceColor,moveBlues,moveReds);
                                            trailerPieces.get(i).setStartTime();
                                        }

                                    }
                                }

                            }
                        }

                        if (shrapnelActive){
                            if (!shrapnelPieces.isEmpty()){
                                for (int i = shrapnelPieces.size() - 1; i >= 0 ; i--) {
                                    if(now - shrapnelPieces.get(i).getStartTime()>200000000.0){
                                        shrapnelPieces.get(i).ability(board, wallPieces);


                                        if (shrapnelPieces.get(i).isExplode()){
                                            board[shrapnelPieces.get(i).getX()][shrapnelPieces.get(i).getY()] = 0;
                                            System.out.println("Explode");

                                            if (whichPlayer%2 != 0){
                                                for (int j = 0; j < 4;j ++){
                                                    int randomDirection = (int) (Math.random()*shrapnelPieces.get(i).findPossibleDirections(shrapnelPieces.get(i).getX(),shrapnelPieces.get(i).getY(),board).size());
                                                    direction = shrapnelPieces.get(i).getPossibleDirections().get(randomDirection);
                                                    moveBlues.add(new MoveBlue(shrapnelPieces.get(i).getX(),shrapnelPieces.get(i).getY(), board, direction));
                                                }
                                            }else {
                                                for (int j = 0; j < 4;j ++){
                                                    int randomDirection = (int) (Math.random()*shrapnelPieces.get(i).findPossibleDirections(shrapnelPieces.get(i).getX(),shrapnelPieces.get(i).getY(),board).size());
                                                    direction = shrapnelPieces.get(i).getPossibleDirections().get(randomDirection);
                                                    moveReds.add(new MoveRed(shrapnelPieces.get(i).getX(),shrapnelPieces.get(i).getY(), board, direction));
                                                }
                                            }
                                            shrapnelPieces.remove(i);


                                            shrapnelActive = false;
                                            updateScreen();
                                            findTotalScore();
                                            lblScore1.setText("Player 1 Score: " + players.get(0).getScore());
                                            lblScore2.setText("Player 2 Score: " + players.get(1).getScore());

                                        }else {
                                            shrapnelPieces.get(i).changeLocation(board);
                                            shrapnelPieces.get(i).setStartTime();
                                        }

                                    }
                                }

                            }

                        }

                        if (changerActive){
                            if (!changerPieces.isEmpty()){
                                for (int i = changerPieces.size() - 1; i >= 0 ; i--) {
                                    if(now - changerPieces.get(i).getStartTime()>200000000.0){
                                        changerPieces.get(i).ability(oppPieceColor,moveBlues,moveReds,board);


                                        if (changerPieces.get(i).isExplode()){
                                            board[changerPieces.get(i).getX()][changerPieces.get(i).getY()] = 0;
                                            System.out.println("Explode");
                                            changerPieces.remove(i);
                                            changerActive = false;
                                            updateScreen();
                                            findTotalScore();
                                            lblScore1.setText("Player 1 Score: " + players.get(0).getScore());
                                            lblScore2.setText("Player 2 Score: " + players.get(1).getScore());

                                        }else {
                                            changerPieces.get(i).changeLocation(board);
                                            changerPieces.get(i).setStartTime();
                                        }

                                    }
                                }

                            }

                        }



                        if (colorBomb){
                            if (whichPlayer%2 == 0){
                                for(int i = 0; i< boardButton.length; i++){
                                    for(int j = 0; j< boardButton[0].length; j++){
                                        if (!(i == 0 || j == 0 || i == boardButton.length - 1 || j == boardButton.length - 1)){
                                            if (board[i][j] == 2){
                                               for (int k = moveReds.size() - 1; k >= 0 ; k--){
                                                   if (moveReds.get(k).getX() == i && moveReds.get(k).getY() == j){
                                                       moveReds.remove(k);
                                                       moveBlues.add(new MoveBlue(i,j,board,direction));
                                                   }

                                               }

                                                board[i][j] = 1;

                                            }
                                        }


                                    }
                                }
                            }else {
                                for(int i = 0; i< boardButton.length; i++){
                                    for(int j = 0; j< boardButton[0].length; j++){
                                        if (!(i == 0 || j == 0 || i == boardButton.length - 1 || j == boardButton.length - 1)){
                                            if (board[i][j] == 1){
                                                for (int k = moveBlues.size() - 1; k >= 0 ; k--){
                                                    if (moveBlues.get(k).getX() == i && moveBlues.get(k).getY() == j){
                                                        moveBlues.remove(k);
                                                        moveReds.add(new MoveRed(i,j,board,direction));
                                                    }

                                                }
                                                board[i][j] = 2;


                                            }
                                        }
                                    }
                                }
                            }
                            colorBomb = false;
                            numTurns++;
                            whichPlayer++;
                            if (whichPlayer%2 == 0){
                                lblTurn.setText("Player 1's Turn");
                            }else {
                                lblTurn.setText("Player 2's Turn");
                            }
                            findTotalScore();
                            lblScore1.setText("Player 1 Score: " + players.get(0).getScore());
                            lblScore2.setText("Player 2 Score: " + players.get(1).getScore());
                        }



                        updateScreen();
                    }

                }.start();
                endGame();




            }
        };

        for (int i = 0; i < boardButton.length; i++) {
            for (int j = 0; j < boardButton[0].length; j++) {
                boardButton[i][j].setOnAction(z);
            }
        }
    }

    public void updateScreen(){
        for (int i = 0; i < boardButton.length; i++){
            for (int j = 0; j < boardButton[0].length; j++){
                if (i == 0 || j == 0 || i == boardButton.length - 1 || j == boardButton.length - 1){
                    boardButton[i][j].setStyle("-fx-background-color: #00FFFF; ");
                }else {
                    boardButton[i][j].setStyle(null);
                }
            }
        }
        for (int i = 0; i < boardButton.length; i++) {
            for (int j = 0; j < boardButton[0].length; j++) {
                if (board[i][j]==0){
                    ImageView g = new ImageView();
                    g.setFitHeight(20);
                    g.setPreserveRatio(true);
                    boardButton[i][j].setGraphic(g);
                }
                else if(board[i][j]==1){
                    ImageView g = new ImageView(blueCircle);
                    g.setFitHeight(20);
                    g.setPreserveRatio(true);
                    boardButton[i][j].setGraphic(g);
                }else if (board[i][j]==2){
                    ImageView g = new ImageView(redCircle);
                    g.setFitHeight(20);
                    g.setPreserveRatio(true);
                    boardButton[i][j].setGraphic(g);
                }
                else if (board[i][j]==3){
                    ImageView g = new ImageView(bombPiece);
                    g.setFitHeight(20);
                    g.setPreserveRatio(true);
                    boardButton[i][j].setGraphic(g);
                }else if (board[i][j]==4){
                    boardButton[i][j].setStyle("-fx-background-color: #66CDAA; ");
                }else if (board[i][j]==5){
                    ImageView g = new ImageView(changerPiece);
                    g.setFitHeight(20);
                    g.setPreserveRatio(true);
                    boardButton[i][j].setGraphic(g);
                }else if (board[i][j]==6){
                    ImageView g = new ImageView(trailerPiece);
                    g.setFitHeight(20);
                    g.setPreserveRatio(true);
                    boardButton[i][j].setGraphic(g);
                }else if (board[i][j]==7){
                    ImageView g = new ImageView(shrapnelPiece);
                    g.setFitHeight(20);
                    g.setPreserveRatio(true);
                    boardButton[i][j].setGraphic(g);

                }
            }
        }
    }


    public void handleBuy(ActionEvent actionEvent) {
        if (!done){
            if (lstItems.getSelectionModel().getSelectedIndex() == 0){
                if (whichPlayer%2 == 0){
                    if (players.get(0).getCurrency() >= 50){
                        typeOfPiece = "Bomb";
                        addBomb = true;
                        players.get(0).subtractCurrency(50);

                    }
                }else {
                    if (players.get(1).getCurrency() >= 50){
                        typeOfPiece = "Bomb";
                        addBomb = true;
                        players.get(1).subtractCurrency(50);
                    }

                }


            }else if (lstItems.getSelectionModel().getSelectedIndex() == 1){
                if (whichPlayer%2 == 0){
                    if (players.get(0).getCurrency() >= 50){
                        typeOfPiece = "Wall";
                        wallActive = true;
                        players.get(0).subtractCurrency(50);
                    }
                }else {
                    if (players.get(1).getCurrency() >= 50){
                        typeOfPiece = "Wall";
                        wallActive = true;
                        players.get(1).subtractCurrency(50);
                    }
                }

                if (wallActive){
                    for (int i = 0; i < boardButton.length; i++) {
                        for (int j = 0; j < boardButton[0].length; j++) {
                            if (i == 0 || j == 0 || i == boardButton.length - 1 || j == boardButton.length - 1){
                                boardButton[i][j].setStyle("-fx-background-color: #00FFFF; ");
                                boardButton[i][j].setDisable(true);
                            }else {
                                boardButton[i][j].setDisable(false);
                            }
                        }
                    }

                }
            }else if (lstItems.getSelectionModel().getSelectedIndex() == 2){
                if (whichPlayer%2 == 0){
                    if (players.get(0).getCurrency() >= 50){
                        changerActive = true;
                        typeOfPiece = "Changer";
                        players.get(0).subtractCurrency(50);
                    }
                }else {
                    if (players.get(1).getCurrency() >= 50){
                        changerActive = true;
                        typeOfPiece = "Changer";
                        players.get(1).subtractCurrency(50);
                    }
                }

            }else if (lstItems.getSelectionModel().getSelectedIndex() == 3){
                if (whichPlayer%2 == 0){
                    if (players.get(0).getCurrency() >= 50){
                        colorBomb = true;
                        typeOfPiece = "Color Bomb";
                        players.get(0).subtractCurrency(50);
                    }
                }else {
                    if (players.get(1).getCurrency() >= 50){
                        colorBomb = true;
                        typeOfPiece = "Color Bomb";
                        players.get(1).subtractCurrency(50);
                    }
                }
            }else if (lstItems.getSelectionModel().getSelectedIndex() == 4){
                if (whichPlayer%2 == 0){
                    if (players.get(0).getCurrency() >= 50){
                        shrapnelActive = true;
                        typeOfPiece = "Shrapnel Piece";
                        players.get(0).subtractCurrency(50);
                    }
                }else {
                    if (players.get(1).getCurrency() >= 50){
                        shrapnelActive = true;
                        typeOfPiece = "Shrapnel Piece";
                        players.get(1).subtractCurrency(50);
                    }
                }
            }else if (lstItems.getSelectionModel().getSelectedIndex() == 5){
                if (whichPlayer%2 == 0){
                    if (players.get(0).getCurrency() >= 50){
                        typeOfPiece = "Trailer Piece";
                        trailerActive = true;
                        players.get(0).subtractCurrency(50);
                    }
                }else {
                    if (players.get(1).getCurrency() >= 50){
                        typeOfPiece = "Trailer Piece";
                        trailerActive = true;
                        players.get(1).subtractCurrency(50);
                    }
                }
            }
            lblCurrency1.setText("Player 1: " + players.get(0).getCurrency());
            lblCurrency2.setText("Player 2: " + players.get(1).getCurrency());
            endGame();
        }


    }

    public void findTotalScore(){
        players.get(0).resetScore();
        players.get(1).resetScore();
//        moveBlues.clear();
//        moveReds.clear();
//
//
//        for (int i = 0; i < boardButton.length; i++) {
//            for (int j = 0; j < boardButton[0].length; j++) {
//                if (board[i][j] == 1){
//                    moveBlues.add(new MoveBlue(i,j,board,direction,stopBlue,snakeActive));
//                }else if (board[i][j] == 2){
//                    moveReds.add(new MoveRed(i,j,board,direction,stopRed,snakeActive));
//                }
//            }
//        }

        if (!moveBlues.isEmpty()){
            for (int i = 0; i < moveBlues.size(); i++){
                players.get(0).incrementScore();
            }
        }else {
            players.get(0).resetScore();
        }


        if (!moveReds.isEmpty()){
            for (int i = 0; i < moveReds.size(); i++){
                players.get(1).incrementScore();
            }
        }else {
            players.get(1).resetScore();
        }
    }

    public void endGame(){
        if (numTurns == 10){
            done = true;
            if (players.get(0).getScore() > players.get(1).getScore()){
                lblTurn.setText("Player 1 Wins!");
            }else if (players.get(1).getScore() > players.get(0).getScore()){
                lblTurn.setText("Player 2 Wins!");
            }else {
                lblTurn.setText("Tie!");
            }
        }

    }
}