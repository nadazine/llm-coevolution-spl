package jab.targeting;

import robocode.AdvancedRobot;
import robocode.HitRobotEvent;
import robocode.HitWallEvent;
import robocode.ScannedRobotEvent;

public class GuessFactorTargeting extends Targeting {

    public GuessFactorTargeting(Module bot) {
        super(bot);
    }

    @Override
    public void run() {
        // Implement guess factor targeting logic here
        while (true) {
            execute();
        }
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        // Guess factor targeting logic on scanned robot
    }

    @Override
    public void onHitRobot(HitRobotEvent e) {
        // Handle hit robot event
    }

    @Override
    public void onHitWall(HitWallEvent e) {
        // Handle hit wall event
    }
}