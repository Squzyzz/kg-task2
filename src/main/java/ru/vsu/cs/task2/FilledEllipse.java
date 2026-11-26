package ru.vsu.cs.task2;

import javafx.scene.paint.Color;

public class FilledEllipse implements RasterShape {
    private final int centerX;
    private final int centerY;
    private final int radiusX;
    private final int radiusY;
    private final Color centerColor;
    private final Color edgeColor;

    public FilledEllipse(int centerX, int centerY, int radiusX, int radiusY, Color centerColor, Color edgeColor) {
        if (radiusX <= 0 || radiusY <= 0) {
            throw new IllegalArgumentException("Полуоси эллипса должны быть больше 0");
        }
        if (centerColor == null || edgeColor == null) {
            throw new IllegalArgumentException("Цвета не могут быть null");
        }
        this.centerX = centerX;
        this.centerY = centerY;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.centerColor = centerColor;
        this.edgeColor = edgeColor;
    }

    public static FilledEllipse fromBounds(int left, int top, int width, int height,
                                           Color centerColor, Color edgeColor) {
        if (width < 2 || height < 2) {
            throw new IllegalArgumentException("Ширина и высота должны быть не меньше 2");
        }
        int rx = width / 2;
        int ry = height / 2;
        return new FilledEllipse(left + rx, top + ry, rx, ry, centerColor, edgeColor);
    }

    @Override
    public void draw(PixelDrawer drawer) {
        double a = radiusX;
        double b = radiusY;

        for (int y = centerY - radiusY; y <= centerY + radiusY; y++) {
            double dy = y - centerY;
            double term = b * b - dy * dy;
            if (term < 0) {
                continue;
            }
            int dxMax = (int) Math.floor((a / b) * Math.sqrt(term));

            for (int x = centerX - dxMax; x <= centerX + dxMax; x++) {
                double dx = x - centerX;
                double t = Math.sqrt((dx / a) * (dx / a) + (dy / b) * (dy / b));
                drawer.drawPixel(x, y, interpolateColor(t));
            }
        }
    }

    private Color interpolateColor(double t) {
        double clamped = Math.max(0.0, Math.min(1.0, t));
        double r = centerColor.getRed() + (edgeColor.getRed() - centerColor.getRed()) * clamped;
        double g = centerColor.getGreen() + (edgeColor.getGreen() - centerColor.getGreen()) * clamped;
        double b = centerColor.getBlue() + (edgeColor.getBlue() - centerColor.getBlue()) * clamped;
        return new Color(r, g, b, 1.0);
    }

    public int getCenterX() {
        return centerX;
    }

    public int getCenterY() {
        return centerY;
    }

    public int getRadiusX() {
        return radiusX;
    }

    public int getRadiusY() {
        return radiusY;
    }
}
