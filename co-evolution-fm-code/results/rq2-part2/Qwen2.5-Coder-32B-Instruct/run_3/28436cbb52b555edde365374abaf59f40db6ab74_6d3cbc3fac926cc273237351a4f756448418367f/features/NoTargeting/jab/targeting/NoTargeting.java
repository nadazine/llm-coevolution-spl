package jab.targeting;
import jab.module.Module;
import jab.module.Targeting;
import robocode.ScannedRobotEvent;
public class NoTargeting extends Targeting {
    public NoTargeting(Module bot) {
        super(bot);
    }
    @Override
    public void target(ScannedRobotEvent e) {
        // Do nothing
    }
}