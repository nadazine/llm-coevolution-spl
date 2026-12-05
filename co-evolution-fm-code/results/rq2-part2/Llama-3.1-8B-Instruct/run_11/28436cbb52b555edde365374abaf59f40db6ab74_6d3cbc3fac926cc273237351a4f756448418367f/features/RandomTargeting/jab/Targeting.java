package jab.targeting;
import java.util.Random;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class RandomTargeting extends Targeting {

    private Random random;

    public RandomTargeting(Module bot) {
        super(bot);
        random = new Random();
    }

    public void target() {
        // implementation for RandomTargeting
        double angle = random.nextDouble() * 2 * Math.PI;
    }
}