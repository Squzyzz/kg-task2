package ru.vsu.cs.task2;

import javafx.scene.paint.Color;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class FilledEllipseTest {

    @Test
    void centerPixelGetsCenterColor() {
        Map<String, Color> pixels = new HashMap<>();
        FilledEllipse ellipse = new FilledEllipse(10, 10, 8, 5, Color.RED, Color.BLUE);

        ellipse.draw((x, y, c) -> pixels.put(x + "," + y, c));

        Color center = pixels.get("10,10");
        assertNotNull(center);
        assertEquals(1.0, center.getRed(), 0.001);
        assertEquals(0.0, center.getBlue(), 0.001);
    }

    @Test
    void boundaryPixelGetsEdgeColor() {
        Map<String, Color> pixels = new HashMap<>();
        FilledEllipse ellipse = new FilledEllipse(10, 10, 8, 5, Color.RED, Color.BLUE);

        ellipse.draw((x, y, c) -> pixels.put(x + "," + y, c));

        Color edge = pixels.get("18,10");
        assertNotNull(edge);
        assertEquals(0.0, edge.getRed(), 0.001);
        assertEquals(1.0, edge.getBlue(), 0.001);
    }

    @Test
    void pixelOutsideEllipseIsNotDrawn() {
        Map<String, Color> pixels = new HashMap<>();
        FilledEllipse ellipse = new FilledEllipse(10, 10, 8, 5, Color.WHITE, Color.BLACK);

        ellipse.draw((x, y, c) -> pixels.put(x + "," + y, c));

        assertNull(pixels.get("18,15"));
        assertNull(pixels.get("10,16"));
    }

    @Test
    void fromBoundsComputesCenterAndRadii() {
        FilledEllipse ellipse = FilledEllipse.fromBounds(10, 20, 40, 30, Color.WHITE, Color.BLACK);

        assertEquals(30, ellipse.getCenterX());
        assertEquals(35, ellipse.getCenterY());
        assertEquals(20, ellipse.getRadiusX());
        assertEquals(15, ellipse.getRadiusY());
    }

    @Test
    void filledCircleDrawsPolymorphicallyWithEqualRadii() {
        Map<String, Color> pixels = new HashMap<>();
        RasterShape shape = new FilledCircle(20, 20, 10, Color.YELLOW, Color.GREEN);

        shape.draw((x, y, c) -> pixels.put(x + "," + y, c));

        assertNotNull(pixels.get("30,20"));
        assertNotNull(pixels.get("10,20"));
        assertNotNull(pixels.get("20,30"));
        assertNotNull(pixels.get("20,10"));
        assertNull(pixels.get("31,20"));
    }

    @Test
    void invalidParametersThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> new FilledEllipse(0, 0, 0, 5, Color.RED, Color.BLUE));
        assertThrows(IllegalArgumentException.class,
                () -> new FilledEllipse(0, 0, 5, -1, Color.RED, Color.BLUE));
        assertThrows(IllegalArgumentException.class,
                () -> new FilledEllipse(0, 0, 5, 5, null, Color.BLUE));
        assertThrows(IllegalArgumentException.class,
                () -> FilledEllipse.fromBounds(0, 0, 1, 10, Color.RED, Color.BLUE));
    }
}
