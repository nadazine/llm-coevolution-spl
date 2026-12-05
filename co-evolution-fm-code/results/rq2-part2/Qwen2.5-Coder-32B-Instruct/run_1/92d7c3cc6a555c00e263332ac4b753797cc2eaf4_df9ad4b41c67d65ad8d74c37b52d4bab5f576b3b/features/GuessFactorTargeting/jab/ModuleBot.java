package jab;

import jab.module.Module;
import jab.targeting.GuessFactorTargeting;

public class ModuleBot extends Module {
    private GuessFactorTargeting guessFactorTargeting;

    public ModuleBot() {
        super();
        guessFactorTargeting = new GuessFactorTargeting(this);
    }

    @Override
    public void onScannedRobot(robocode.ScannedRobotEvent event) {
        guessFactorTargeting.onScannedRobot(event);
        super.onScannedRobot(event);
    }

    @Override
    public void onHitRobot(robocode.HitRobotEvent event) {
        guessFactorTargeting.onHitRobot(event);
        super.onHitRobot(event);
    }

    @Override
    public void onHitByBullet(robocode.HitByBulletEvent event) {
        guessFactorTargeting.onHitByBullet(event);
        super.onHitByBullet(event);
    }

    @Override
    public void fire(double power) {
        guessFactorTargeting.fire(power);
        super.fire(power);
    }
}