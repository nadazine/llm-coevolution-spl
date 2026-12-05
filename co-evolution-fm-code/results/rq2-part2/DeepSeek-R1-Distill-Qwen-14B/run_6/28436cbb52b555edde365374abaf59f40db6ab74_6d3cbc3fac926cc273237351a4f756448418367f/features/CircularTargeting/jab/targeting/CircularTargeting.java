package jab.targeting;

import java.util.Random;

public class CircularTargeting extends Targeting {
    private Random random;

    public CircularTargeting(Module bot) {
        super(bot);
        random = new Random();
    }

    public void aim() {
        double angle = (360 * random.nextDouble()) % 360;
        bot.gun.setAngle(angle);
    }
}