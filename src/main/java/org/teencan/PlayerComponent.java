package org.teencan;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Rectangle2D;

public abstract class PlayerComponent<T extends Shape> {
    private Color color;
    private T component;

    public abstract void drawComponent();

    public T getComponent() {
        return component;
    }

    public void setComponent(T component) {
        this.component = component;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }
}
