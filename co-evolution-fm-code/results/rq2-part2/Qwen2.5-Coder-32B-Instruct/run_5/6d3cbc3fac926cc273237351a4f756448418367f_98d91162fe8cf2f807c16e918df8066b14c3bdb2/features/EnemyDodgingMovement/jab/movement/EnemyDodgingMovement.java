package jab.movement;
import jab.module.Module;
import jab.module.BotInfo;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
public class EnemyDodgingMovement extends Movement {
    private double lastEnemyBearing = 0;
    public EnemyDodgingMovement(Module bot) {
        super(bot);
    }
    @Override
    public void move() {
        AdvancedRobot robot = (AdvancedRobot) bot.robot;
        double dodgeAngle = 180 - (lastEnemyBearing - robot.getHeading());
        robot.turnRight(dodgeAngle);
        robot.ahead(100);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        lastEnemyBearing = e.getBearing();
    }
}