package com.example;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Line;

public class Backdrop {

    public static Group buildBackdrop(double width, double height, int rows) {

        Group g = new Group();

        // ----- STRIPED CARNIVAL BACKDROP -----

        int stripeCount = 12;
        double stripeWidth = width / stripeCount;

        for (int i = 0; i < stripeCount; i++) {
            Rectangle stripe = new Rectangle(
                    i * stripeWidth, 0,
                    stripeWidth,
                    height
            );

            stripe.setFill(i % 2 == 0 ? Color.RED : Color.WHITE);
            g.getChildren().add(stripe);
        }

        // ----- WOODEN SHELVES IN FRONT -----

        double shelfThickness = 22;
        double gapBetweenRows = height / (rows + 1);

        for (int r = 1; r <= rows; r++) {
            Rectangle shelf = new Rectangle(
                    0,
                    r * gapBetweenRows,
                    width,
                    shelfThickness
            );

            shelf.setFill(Color.SADDLEBROWN);

            // darker shadow on top edge
            Line shadow = new Line(
                    0,
                    r * gapBetweenRows,
                    width,
                    r * gapBetweenRows
            );
            shadow.setStroke(Color.rgb(50, 30, 10));
            shadow.setStrokeWidth(4);

            g.getChildren().addAll(shadow, shelf);
        }

        return g;
    }
}
