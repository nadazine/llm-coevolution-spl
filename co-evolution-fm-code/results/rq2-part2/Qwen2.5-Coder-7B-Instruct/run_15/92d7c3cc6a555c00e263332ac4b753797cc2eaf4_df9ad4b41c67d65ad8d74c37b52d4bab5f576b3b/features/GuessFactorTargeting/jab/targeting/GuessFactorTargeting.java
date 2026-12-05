package jab.targeting;

import jab.module.BotInfo;
import jab.module.Targeting;

public class GuessFactorTargeting implements Targeting {
    @Override
    public void target(BotInfo bot) {
        System.out.println("Guessing target energy");
        // Add logic to guess target energy and update bot's target if necessary
    }
}