package jab.targeting;

import java.util.Random;
import jab.module.BulletInfo;
import jab.module.Targeting;

public class GuessFactorTargeting implements Targeting {
    private Random random = new Random();

    public GuessFactorTargeting(Module bot) {}

    public double target(double distance) {
        return distance * (0.9 + random.nextDouble() * 0.1);
    }
}