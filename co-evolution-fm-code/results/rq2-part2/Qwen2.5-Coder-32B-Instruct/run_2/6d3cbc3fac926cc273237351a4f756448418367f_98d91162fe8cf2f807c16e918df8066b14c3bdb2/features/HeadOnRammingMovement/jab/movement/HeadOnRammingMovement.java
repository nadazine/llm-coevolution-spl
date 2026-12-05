package jab.movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class HeadOnRammingMovement extends Movement {
    public HeadOnRammingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement head-on ramming movement logic here
        getBot().turnRadarRight(360);
        getBot().turnGunRight(-90);
        getBot().ahead(100);
    }
}