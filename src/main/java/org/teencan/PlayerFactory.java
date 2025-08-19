package org.teencan;

import java.awt.*;
import java.awt.geom.Rectangle2D;

public class PlayerFactory {

    private final double playerWidth = 60;
    private final double playerHeigh = 70;

    public Player makePlayer(Class<? extends Shape> shapeClass, double posX, double posY, Color color) {

        if(shapeClass == Rectangle2D.class) {
            RectangleComponent rectangleComponent = new RectangleComponent(playerWidth, playerHeigh, color);
            return new Player(rectangleComponent, posX, posY);
        }
        else {
            RectangleComponent rectangleComponent = new RectangleComponent(playerWidth, playerHeigh, color);
            return new Player(rectangleComponent, posX, posY);
        }
    }

}
