package jab.module;

import jab.module.Module;
import jab.targeting.Targeting;

public class Targeting {
    private Module bot;
    private Targeting currentTargeting;

    public Targeting(Module bot) {
        this.bot = bot;
        this.currentTargeting = new HeadOnTargeting(bot);
    }

    public void setTargeting(Targeting targeting) {
        this.currentTargeting = targeting;
    }

    public void target() {
        currentTargeting.target();
    }
}