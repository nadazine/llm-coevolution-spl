package jab.targeting;

import java.util.Random;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class GuessFactorTargeting extends Targeting {

    private double guessFactor;
    private Random random;

    public GuessFactorTargeting(Module bot) {
        super(bot);
        guessFactor = 1.0;
        random = new Random();
    }

    public void target() {
        BotInfo enemy = bot.enemy;
        if (enemy != null) {
            double predictedX = enemy.x + enemy.dx * guessFactor;
            double predictedY = enemy.y + enemy.dy * guessFactor;
            bot targetingX = predictedX;
            bot targetingY = predictedY;
        }
    }

    public void adjustGuessFactor(double factor) {
        guessFactor = factor;
    }
}