package jab.movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import jab.module.Module;

public class EnemyDodgingMovement extends Movement {
    public EnemyDodgingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement enemy dodging movement logic here
        getBot().turnRight(360);
        getBot().ahead(100);
    }
}