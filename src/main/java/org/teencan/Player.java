package org.teencan;

import java.awt.*;
import java.awt.geom.Rectangle2D;

public abstract class Player extends Entity{

    public Player(double posX, double posY, double width, double heigh, double boundOffset) {
        this.setBounds(new Rectangle2D.Double(posX, posY, width * boundOffset, heigh * boundOffset));
    }

    public abstract void drawPlayerWithBoundingBox(Graphics2D graphics2D);
    public abstract void drawBoundingBox(Graphics2D graphics2D);

}
