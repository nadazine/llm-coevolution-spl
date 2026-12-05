package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

import java.util.ArrayList;
import java.util.Iterator;

public class MinimumRiskMovement extends Movement {
    private AdvancedRobot robot;
    private ArrayList<BotInfo> enemies;
    private double safeX, safeY;
    private double safeRadius = 50;

    public MinimumRiskMovement(Module bot) {
        super(bot);
        robot = bot.robot;
        enemies = new ArrayList<>(bot.botsInfo.values());
        calculateSafeArea();
    }

    public void onScannedRobot(ScannedRobotEvent scannedRobotEvent) {
        iterUpdate(scannedRobotEvent);
        calculateSafeArea();
    }

    private void iterUpdate(ScannedRobotEvent scannedRobotEvent) {
        Iterator<BotInfo> iterEnemies = enemies.iterator();
        boolean enemyPresent = false;
        while(iterEnemies.hasNext()) {
            BotInfo enemy = iterEnemies.next();
            if (enemy.name.equals(scannedRobotEvent.getName())) {
                enemyPresent = true;
                enemy.updateData(scannedRobotEvent);
            }
        }
        if (!enemyPresent) {
            BotInfo newEnemy = new BotInfo(scannedRobotEvent);
            enemies.add(newEnemy);
        }
    }

    private void calculateSafeArea() {
        safeX = robot.getX();
        safeY = robot.getY();
        for(BotInfo botInfo : enemies) {
            safeX = safeX - (botInfo.getX() - safeX) / safeRadius;
            safeY = safeY - (botInfo.getY() - safeY) / safeRadius;
        }
        safeX = safeX % 800;
        safeY = safeY % 600;
    }

    public void move() {
        double currX = robot.getX(), currY = robot.getY();
        double heading = Math.toDegrees(Math.atan2(safeY - currY, safeX - currX));
        double distance = Math.sqrt(Math.pow(currX - safeX, 2) + Math.pow(currY - safeY, 2));
        robot.setTurnRight(heading - robot.getHeading());
        robot.setAhead(distance);
    }
}