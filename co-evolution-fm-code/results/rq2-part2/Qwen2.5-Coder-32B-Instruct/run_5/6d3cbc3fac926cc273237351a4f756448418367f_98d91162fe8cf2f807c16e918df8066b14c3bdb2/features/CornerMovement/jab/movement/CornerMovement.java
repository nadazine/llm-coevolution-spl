package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;
public class CornerMovement extends Movement {
    private int corner = 1;
    public CornerMovement(Module bot) {
        super(bot);
    }
    @Override
    public void move() {
        AdvancedRobot robot = (AdvancedRobot) bot.robot;
        robot.turnRight(corner * 90);
        robot.ahead(100);
        corner = (corner + 1) % 4;
    }
}