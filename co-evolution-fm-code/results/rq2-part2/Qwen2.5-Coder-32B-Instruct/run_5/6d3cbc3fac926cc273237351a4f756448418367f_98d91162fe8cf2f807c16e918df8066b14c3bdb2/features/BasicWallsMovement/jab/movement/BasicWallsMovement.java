package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;
public class BasicWallsMovement extends Movement {
    public BasicWallsMovement(Module bot) {
        super(bot);
    }
    @Override
    public void move() {
        AdvancedRobot robot = (AdvancedRobot) bot.robot;
        robot.ahead(100);
        // Basic movement logic near walls
    }
}