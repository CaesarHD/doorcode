package org.teencan;

import java.awt.*;
import java.awt.geom.Rectangle2D;

public abstract class Entity {

    private Rectangle2D bounds;

    public abstract void draw(Graphics2D graphics2D);
    public abstract boolean intersectsWith(Entity entity);

    public Rectangle2D getBounds() {
        return bounds;
    }
    public void setBounds(Rectangle2D bounds) {
        this.bounds = bounds;
    }
}
