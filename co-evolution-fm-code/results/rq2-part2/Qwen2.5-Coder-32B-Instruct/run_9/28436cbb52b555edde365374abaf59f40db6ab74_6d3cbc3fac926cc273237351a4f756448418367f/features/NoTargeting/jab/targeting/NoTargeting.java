package jab.targeting;

import jab.module.Module;

public class NoTargeting extends Module {

    public NoTargeting(Module bot) {
        super(bot);
    }

    public void onUpdate(ScannedRobotEvent e) {
        // Implementation for no targeting
    }
}