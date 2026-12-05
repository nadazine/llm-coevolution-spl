package jab.targeting;
import jab.module.Module;
import jab.module.Targeting;
import java.util.Random;
public class RandomTargeting extends Targeting {
    private final Random random = new Random();
    public RandomTargeting(Module bot) {
        super(bot);
    }

    @Override
    public void target() {
        // Implement random targeting logic here
        // For example: Select a random direction to target
        bot.turnRadar(random.nextDouble() * 360);
    }
}