package jab.targeting;

import java.util.Random;

public class RandomTargeting extends Targeting {
    private Random random;

    public RandomTargeting(Module bot) {
        super(bot);
        random = new Random();
    }

    public void aim() {
        double angle = random.nextDouble() * 360;
        bot.gun.setAngle(angle);
    }
}