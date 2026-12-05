package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;
import robocode.AdvancedRobot;

public class CornerMovement extends Movement {

    private double cornerIndex = 0;
    private double[][] corners = {
            {18, 18}, {782, 18}, {18, 582}, {782, 582}
    };

    public CornerMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
       AdvancedRobot robot = bot.robot;
        double[] corner = corners[(int) cornerIndex];
        double distance = Math.sqrt(Math.pow(robot.getX() - corner[0], 2) + Math.pow(robot.getY() - corner[1], 2));
        if(distance < 50) {
            cornerIndex = (++cornerIndex) % corners.length;
            corner = corners[(int) cornerIndex];
        }
        double bearing = Math.toDegrees(Math.atan2(corner[1] - robot.getY(), corner[0] - robot.getX()));
        robot.setTurnRight(bearing - robot.getHeading());
        robot.setAhead(distance);
    }
}