package org.teencan;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RectangularShape;

public class PlayerFactory {

    private static final double BOUND_OFFSET = 70;

    public Player makePlayer(PlayerType type, double posX, double posY) {

        Player player = null;

        if(type == PlayerType.WITCH) {
            player = new Witch(posX, posY, BOUND_OFFSET);
        }
        else {

        }
        return player;
    }

}
