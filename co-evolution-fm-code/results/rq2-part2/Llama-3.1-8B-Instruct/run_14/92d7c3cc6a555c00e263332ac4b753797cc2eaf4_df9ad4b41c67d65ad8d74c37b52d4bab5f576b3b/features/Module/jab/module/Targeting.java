package jab.module;

import java.util.Iterator;

public abstract class Targeting extends Module {

    public Targeting(Module bot) {
        super(bot);
    }

    public void target(BotInfo botInfo) {
        // Temporary implementation
    }

    public static class GuessFactorTargeting extends Targeting {

        public GuessFactorTargeting(Module bot) {
            super(bot);
        }

        @Override
        public void target(BotInfo botInfo) {
            // Logic to implement GuessFactorTargeting
        }

    }

}