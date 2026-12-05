package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

import java.util.Random;

public class RandomAreaMovement extends Movement {

    private final Random random = new Random();

    @Override
    public void move() {
        // Implement random area movement logic
        bot.setAhead(random.nextInt(300));
        bot.setTurnRight(random.nextInt(360));
    }

}