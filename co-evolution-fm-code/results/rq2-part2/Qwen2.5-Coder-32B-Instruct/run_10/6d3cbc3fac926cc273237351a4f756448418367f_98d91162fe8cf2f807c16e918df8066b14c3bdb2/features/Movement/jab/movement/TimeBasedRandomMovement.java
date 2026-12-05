package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;

import java.util.Random;

public class TimeBasedRandomMovement extends Movement {

    private final Random random = new Random();

    public TimeBasedRandomMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement time-based random movement logic
        long time = bot.getTime();
        bot.setAhead(random.nextInt((int) time % 300));
        bot.setTurnRight(random.nextInt(360));
    }

}