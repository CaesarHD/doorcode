package org.teencan;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RectangularShape;

public class PlayerFactory {

    private static final double BOUND_OFFSET = 70;

    public <T> Player makePlayer(Class<T> type, double posX, double posY) {

        Player player = null;

        if(type == Witch.class) {
            player = new Witch(posX, posY, BOUND_OFFSET);
        }
        else if(type == Warrior.class){
            player = new Warrior(posX, posY, BOUND_OFFSET);
        }
        return player;
    }

}
