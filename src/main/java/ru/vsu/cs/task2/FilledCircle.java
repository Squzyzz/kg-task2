package ru.vsu.cs.task2;

import javafx.scene.paint.Color;

public class FilledCircle extends FilledEllipse {
    public FilledCircle(int centerX, int centerY, int radius, Color centerColor, Color edgeColor) {
        super(centerX, centerY, radius, radius, centerColor, edgeColor);
    }
}
