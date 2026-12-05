package jab.movement;
import jab.module.Module;
import jab.module.BotInfo;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
public class DistancingMovement extends Movement {
    private boolean distancing = false;
    public DistancingMovement(Module bot) {
        super(bot);
    }
    @Override
    public void move() {
        AdvancedRobot robot = (AdvancedRobot) bot.robot;
        if (distancing) {
            robot.turnRight(bot.enemy.bearing);
            robot.backward(100);
        } else {
            robot.turnRight(bot.enemy.bearing);
            robot.ahead(100);
        }
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        if (e.getDistance() < 200) {
            distancing = true;
        } else {
            distancing = false;
        }
    }
}