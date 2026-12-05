package jab.targeting;
import jab.module.Module;

public class NullTargeting extends FeatureTargeting {
    public NullTargeting(Module bot) {
        super(bot);
    }

    public void target() {
        // implementation of no targeting
    }
}