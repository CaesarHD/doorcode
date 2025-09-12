package org.teencan;

import java.awt.*;
import java.awt.geom.Rectangle2D;

public class Witch extends Player {

    private static final double WIDTH_RATIO = 1;
    private static final double HEIGH_RATIO = 1;

    private static final double BODY_WIDTH_RATIO = 0.7;
    private static final double BODY_HEIGH_RATIO = 1;

    private static final double HEAD_WIDTH_RATIO = 0.3;
    private static final double HEAD_HEIGH_RATIO = 0.4;

    private static final Color COLOR = Color.BLUE;


    public Witch(double posX, double posY, double boundOffset) {
        super(posX, posY, WIDTH_RATIO, HEIGH_RATIO, boundOffset);
    }

    public void drawBody(Graphics2D graphics2D) {
        graphics2D.setColor(COLOR);
        Rectangle2D.Double body = new Rectangle2D.Double(this.getBounds().getX(),
                this.getBounds().getY(),
                this.getBounds().getWidth() * BODY_WIDTH_RATIO,
                this.getBounds().getHeight() * BODY_HEIGH_RATIO);
        graphics2D.fill(body);
    }


    public void drawHead(Graphics2D graphics2D) {
        graphics2D.setColor(Color.BLACK);
        Rectangle2D.Double body = new Rectangle2D.Double(
                this.getBounds().getX() + BODY_WIDTH_RATIO * this.getBounds().getWidth(),
                this.getBounds().getY() + 0.1 * this.getBounds().getHeight(),
                this.getBounds().getWidth() * HEAD_WIDTH_RATIO,
                this.getBounds().getHeight() * HEAD_HEIGH_RATIO);
        graphics2D.fill(body);
    }


    @Override
    public void draw(Graphics2D graphics2D) {
        drawBody(graphics2D);
        drawHead(graphics2D);
    }

    @Override
    public boolean intersectsWith(Entity entity) {
        return this.getBounds().intersects(entity.getBounds());
    }

    @Override
    public void drawPlayerWithBoundingBox(Graphics2D graphics2D) {
        draw(graphics2D);
        drawBoundingBox(graphics2D);
    }

    @Override
    public void drawBoundingBox(Graphics2D graphics2D) {
        graphics2D.setColor(Color.RED);
        graphics2D.draw(this.getBounds());
    }


}
