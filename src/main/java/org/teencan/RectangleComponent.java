package org.teencan;

import java.awt.*;
import java.awt.geom.Rectangle2D;

public class RectangleComponent extends PlayerComponent<Rectangle2D>{

    public RectangleComponent(double width, double heigh, Color color) {
        this.setComponent(new Rectangle2D.Double(0, 0, width, heigh));
        this.setColor(color);
    }

    @Override
    public void drawComponent() {

    }
}
