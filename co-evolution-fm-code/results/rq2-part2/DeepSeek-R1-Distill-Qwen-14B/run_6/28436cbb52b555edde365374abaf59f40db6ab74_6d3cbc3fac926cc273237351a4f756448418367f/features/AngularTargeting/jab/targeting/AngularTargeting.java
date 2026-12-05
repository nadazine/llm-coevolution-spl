package jab.targeting;

import java.util.Random;

public class AngularTargeting extends Targeting {
    private Random random;

    public AngularTargeting(Module bot) {
        super(bot);
        random = new Random();
    }

    public void aim() {
        double angle = (180 * random.nextDouble()) % 180;
        bot.gun.setAngle(angle);
    }
}