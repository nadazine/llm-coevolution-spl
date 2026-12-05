package jab.targeting;
import java.util.Random;
import jab.module.Module;
import jab.module.BotInfo;

public class HeadOnTargeting extends Targeting {

    public HeadOnTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        Random random = new Random();
        double angle = random.nextDouble() * 360;
        BotInfo closest = bot.botsInfo.get(closestGuy());
        bot.setTarget(closest.getXPosition(), closest.getYPosition(), Math.toRadians(angle));
    }

    private String closestGuy() {
        // Find the closest enemy bot
    }

}