package org.teencan;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Dimension2D;
import java.awt.geom.Rectangle2D;

public class Player extends JComponent {

    private final PlayerComponent<? extends Shape> body;
    private final PlayerComponent<? extends Shape> head;

    private double posX;
    private double posY;


    public<T extends Shape> Player(PlayerComponent<T> playerComponent, double posX, double posY) {
        body = playerComponent;
        head = playerComponent;

    }

    public void drawPlayer(Graphics2D graphics2D) {
        graphics2D.setColor(body.getColor());
        graphics2D.fill(body.getComponent());
        graphics2D.fill(head.getComponent());
    }

}
