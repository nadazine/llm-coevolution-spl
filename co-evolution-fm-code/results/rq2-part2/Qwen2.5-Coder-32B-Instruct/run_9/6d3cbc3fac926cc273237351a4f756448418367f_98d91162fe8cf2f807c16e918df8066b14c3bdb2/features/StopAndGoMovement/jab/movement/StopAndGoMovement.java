package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class StopAndGoMovement extends Movement {
    private boolean moving = true;
    
    public StopAndGoMovement(Module bot) {
        super(bot);
    }
    
    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        if (moving) {
            robot.setAhead(100);
        } else {
            robot.setBack(100);
        }
        moving = !moving;
    }
}