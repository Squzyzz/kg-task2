package ru.vsu.cs.task2;

import javafx.scene.paint.Color;

@FunctionalInterface
public interface PixelDrawer {
    void drawPixel(int x, int y, Color color);
}
