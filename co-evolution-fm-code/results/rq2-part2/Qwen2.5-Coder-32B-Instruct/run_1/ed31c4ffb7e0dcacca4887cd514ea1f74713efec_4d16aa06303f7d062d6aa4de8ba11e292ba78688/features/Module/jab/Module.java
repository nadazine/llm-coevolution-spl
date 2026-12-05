package jab.module;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import java.util.ArrayList;
import java.util.HashMap;

public abstract class Module extends AdvancedRobot {
    public Gun gun;
    public Movement movement;
    public Radar radar;
    public SelectEnemy selectEnemy;
    public Targeting targeting;
    public HashMap<String, BotInfo> botsInfo;
    public ArrayList<BulletInfo> myBullets;
    public ArrayList<BulletInfo> enemyBullets;
    public BotInfo enemy;

    public void run() {
        // existing run method implementation
    }

    public void onScannedRobot(ScannedRobotEvent e) {
        // existing onScannedRobot method implementation
    }

    // other methods...
}