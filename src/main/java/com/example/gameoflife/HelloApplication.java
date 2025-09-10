package com.example.gameoflife;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        GameOfLife game = new GameOfLife(50, 30);

        game.setCell(5, 5, true);
        game.setCell(6, 5, true);
        game.setCell(7, 5, true);
        game.setCell(7, 4, true);
        game.setCell(6, 3, true);
        game.setCell(10, 19, true);

        Canvas canvas = new Canvas(1000, 600);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        // Dessiner la grille
        for (int y = 0; y < game.getHeight(); y++) {
            for (int x = 0; x < game.getWidth(); x++) {
                if (game.getCell(x, y)) {
                    gc.setFill(Color.BLACK);
                    gc.fillRect(x * 20, y * 20, 20, 20); // Chaque cellule fait 20x20 pixels
                    // Les * 20 sont pour matcher la taille de la grille et celle de la cellule
                }
            }
        }

        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds( 0.01), e -> {
            game.nextGeneration();
            redrawCanvas(canvas, game);
        }));
        timeline.setCycleCount(Timeline.INDEFINITE); // Répète indéfiniment
        timeline.play(); // Démarre l'horloge

        VBox root = new VBox(canvas);

        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Jeu de la vie");
        stage.show();
    }

    private void redrawCanvas(Canvas canvas, GameOfLife game) {
        GraphicsContext gc = canvas.getGraphicsContext2D();

        // Effacer tout le canvas
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());

        // Redessiner toutes les cellules
        for (int y = 0; y < game.getHeight(); y++) {
            for (int x = 0; x < game.getWidth(); x++) {
                if (game.getCell(x, y)) {
                    gc.setFill(Color.BLACK);
                    gc.fillRect(x * 20, y * 20, 20, 20);
                }
            }
        }
    }

    public static void main(String[] args) {
        launch();
    }
}