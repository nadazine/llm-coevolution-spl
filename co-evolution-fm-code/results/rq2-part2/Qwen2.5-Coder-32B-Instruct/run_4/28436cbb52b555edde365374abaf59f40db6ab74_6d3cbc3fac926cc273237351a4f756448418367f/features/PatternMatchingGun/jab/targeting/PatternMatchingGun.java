package jab.targeting;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class PatternMatchingGun extends Targeting {

    public PatternMatchingGun(Module bot) {
        super(bot);
    }

    public void target() {
        // Implementation for Pattern Matching Gun
        System.out.println("Pattern Matching Gun");
    }

}