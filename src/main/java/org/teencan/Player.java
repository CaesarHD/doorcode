package org.teencan;

import java.awt.*;
import java.awt.geom.Rectangle2D;

public abstract class Player {

    private Rectangle2D bounds;

    public Player(double posX, double posY, double width, double heigh, double boundOffset) {
        this.bounds = new Rectangle2D.Double(posX, posY, width * boundOffset, heigh * boundOffset);
    }

    public abstract void drawPlayer(Graphics2D graphics2D);

    public abstract void drawPlayerWithBoundingBox(Graphics2D graphics2D);

    public abstract void drawBoundingBox(Graphics2D graphics2D);

    public Rectangle2D getBounds() {
        return bounds;
    }

    public void setBounds(Rectangle2D bounds) {
        this.bounds = bounds;
    }
}
