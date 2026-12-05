package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;
public class MinimumRiskMovement extends Movement {
    public MinimumRiskMovement(Module bot) {
        super(bot);
    }
    @Override
    public void move() {
        AdvancedRobot robot = (AdvancedRobot) bot.robot;
        double riskDirection = (Math.random() < 0.5) ? 1 : -1;
        robot.turnRight(riskDirection * 45);
        robot.ahead(100);
    }
}