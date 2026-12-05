package jab.module;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Radar;

public class GuessFactorTargeting extends Targeting {

    public GuessFactorTargeting(Module bot) {
        super(bot);
    }

    public TargetInfo target() {
        int left = bot.left;
        int right = bot.right;
        int below = bot.below;
        int above = bot.above;
        // implementing GuessFactorTargeting logic
        return new TargetInfo(left, right, below, above);
    }

}