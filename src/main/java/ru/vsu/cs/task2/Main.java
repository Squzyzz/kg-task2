package ru.vsu.cs.task2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.PixelWriter;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.List;

public class Main extends Application {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;

    @Override
    public void start(Stage stage) {
        Canvas canvas = new Canvas(WIDTH, HEIGHT);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, WIDTH, HEIGHT);

        PixelWriter writer = gc.getPixelWriter();
        PixelDrawer drawer = (x, y, color) -> {
            if (x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT) {
                writer.setColor(x, y, color);
            }
        };

        List<RasterShape> shapes = List.of(
                new FilledEllipse(220, 170, 140, 80, Color.YELLOW, Color.CRIMSON),
                new FilledEllipse(560, 210, 75, 130, Color.LIGHTCYAN, Color.DARKBLUE),
                new FilledCircle(240, 420, 95, Color.LIGHTGREEN, Color.DARKGREEN),
                FilledEllipse.fromBounds(430, 360, 220, 140, Color.WHITE, Color.PURPLE),
                new FilledEllipse(780, 560, 100, 90, Color.ORANGE, Color.BROWN)
        );

        for (RasterShape shape : shapes) {
            shape.draw(drawer);
        }

        stage.setTitle("Task 2 - Rasterized Ellipses");
        stage.setScene(new Scene(new StackPane(canvas), WIDTH, HEIGHT));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
