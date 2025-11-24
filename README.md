# Tile‑Wars

**Language:** Java  
**Framework / Tools:** JavaFX, FXML  

## Overview  
Tile‑Wars is a Java-based strategy board game where two players compete to dominate the board. Players place tiles on a grid and can use special pieces (like bombs, changers, and shrapnel) to affect the game state. The goal is to control the most tiles when no legal moves remain.

## Features  
- Two-player mode (Blue vs Red)  
- Multiple special pieces with unique effects:
  - **Bomb**: removes surrounding tiles  
  - **Shrapnel**: can jump or remove pieces  
  - **Changer**: flips opponent tiles  
- Graphical user interface built with JavaFX  
- Resource images for game pieces  
- Modular Java project structure with Maven wrapper

## How to Run  
1. Clone the repository:  
   ```bash
   git clone https://github.com/Srujan57/Tile-Wars.git
Navigate into the project folder:
bash
Copy code
cd Tile-Wars
Option 1 – Using Maven wrapper:
bash
Copy code
./mvnw clean javafx:run   # Mac/Linux
mvnw.cmd clean javafx:run # Windows

2 – Using IntelliJ IDEA:
Open IntelliJ IDEA → File → Open → select the project folder
Run the HelloApplication class

Game Rules (Summary):
-Players alternate turns placing their pieces on empty grid positions.
-Special pieces trigger additional effects:
  -Bomb removes nearby tiles
  -Shrapnel jumps over tiles or removes them
  -Changer flips the color of opponent tiles
-The player controlling the most tiles at the end wins.

Skills & Concepts Demonstrated:
-Object-Oriented Programming: classes like Player, Piece and subclasses (BombPiece, ShrapnelPiece, Changer)
-JavaFX GUI design using FXML (hello-view.fxml)
-Module system (module-info.java)
-Build automation and dependency management with Maven (pom.xml, .mvn/)
-Asset management for images and UI components
-Strategy game logic: board state, turns, and win conditions

Possible Future Enhancements:
-Add AI opponent for single-player mode
-Expand board size or multiple levels/maps
-Add animations for special pieces
-Save/load game state
-Networked multiplayer mode

License
This project is free to view and use. 
---
