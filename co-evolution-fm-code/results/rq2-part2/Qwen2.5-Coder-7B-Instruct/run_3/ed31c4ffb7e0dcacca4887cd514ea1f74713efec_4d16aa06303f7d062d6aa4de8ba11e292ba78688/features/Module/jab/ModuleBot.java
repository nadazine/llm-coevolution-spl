package jab;

import jab.module.Module;
import jab.module.Radar;
import jab.module.Targeting;

public class ModuleBot extends Module {
    private Radar radar = new SpinningRadar(this);
    private Targeting targeting;

    public ModuleBot() {
        targeting = createTargeting();
    }

    private Targeting createTargeting() {
        // Dynamic creation of targeting implementation based on feature model
        return new HeadOnTargeting(this);
    }
}

public class HeadOnTargeting implements Targeting {
    private ModuleBot bot;

    public HeadOnTargeting(ModuleBot bot) {
        this.bot = bot;
    }

    @Override
    public void target() {
        // Implementation of head-on targeting logic
    }
}

public interface Targeting {
    void target();
}