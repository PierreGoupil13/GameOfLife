package com.example.gameoflife;

public class GameOfLife {

    private boolean[][] board; // Le [][] permet de faire une matrice => donc une grille
    private int width, height;

    public GameOfLife(int width, int height) {
        this.width = width;
        this.height = height;
        board = new boolean[height][width];
    }

    public void setCell(int x, int y, boolean state) {
        // Vérifie que les coordonnées sont dans les limites de la grille
        if (x >= 0 && x < width && y >= 0 && y < height) {
            board[y][x] = state;
        }
    }

    public int countNeighboors(int x, int y) {
        int count = 0;

        for (int dy = -1; dy <= 1; dy++) {
            for (int dx = -1; dx <= 1; dx++) {
                // Ces deux for oscille entre -1 et 1 donc on a tout nos couples de coordonées
                if (dx == 0 && dy == 0) continue; // Ignore la cellule

                int newX = x + dx;
                int newY = y + dy;

                if (newX >= 0 && newX < width && newY >= 0 && newY < height) { // Gère les cas des bordures
                    if (board[newY][newX]) {
                        count++;
                    }
                }
            }
        }

        return count;
    }

    public void nextGeneration() {
        boolean[][] copyBoard = new boolean[height][width]; // Juste une nouvelle grille, pas de copie

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                // Nombre de voisins
                int neighbours = countNeighboors(x, y);
                // On check si la cellule actuelle est vivante
                boolean isAlive = board[y][x];

                if (isAlive) {
                    // Cellule vivante, on utilise le nombre de voisins et on profite de son type boolean
                    copyBoard[y][x] = (neighbours == 2 || neighbours == 3);
                } else {
                    copyBoard[y][x] = (neighbours == 3);
                }
                // On simplifie le code avec cette methode
            }
        }

        board = copyBoard;
    }

    public boolean getCell(int x, int y) {
        return board[y][x];
    }

    public int getWidth() {return width;}
    public int getHeight() {return height;}
}
