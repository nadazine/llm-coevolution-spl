package jab;

import jab.module.BotInfo;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import robocode.WinEvent;
import robocode.RobotDeathEvent;

import java.awt.*;
import java.util.HashMap;

public class ModuleBot extends AdvancedRobot {
    public Info info;
    public Statistics stats;
    public Module module;
    public SmartWaveManager smartWaveManager;
    public HashMap<String, BotInfo> botsInfo;
    public BotInfo enemy;
    public Movement selectedMovement;

    public ModuleBot() {
        info = new Info();
        stats = new Statistics();
        module = new Module(this);
        smartWaveManager = new SmartWaveManager(this);
        selectedMovement = new BasicWallsMovement(module);
        botsInfo = new HashMap<>();
        enemy = new BotInfo();
    }

    public void run() {
        module.start();
        while (true) {
            selectedMovement.move();
            module.update();
            execute();
        }
    }

    public void onScannedRobot(ScannedRobotEvent e) {
        module.onScannedRobot(e);
    }

    public void onRobotDeath(RobotDeathEvent e) {
        module.onRobotDeath(e);
    }

    public void onWin(WinEvent w) {
        module.onWin(w);
    }

    public void onPaint(Graphics2D g) {
        module.onPaint(g);
    }
}