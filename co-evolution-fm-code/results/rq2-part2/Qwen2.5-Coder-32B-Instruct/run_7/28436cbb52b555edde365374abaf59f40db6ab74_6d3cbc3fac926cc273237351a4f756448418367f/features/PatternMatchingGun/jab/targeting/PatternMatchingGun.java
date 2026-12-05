package jab.targeting;

import jab.module.Module;
import jab.module.Targeting;

public class PatternMatchingGun extends Targeting {

    public PatternMatchingGun(Module bot) {
        super(bot);
    }

    public void target() {
        // Implement pattern matching gun logic here
        System.out.println("Pattern Matching Gun");
    }

}