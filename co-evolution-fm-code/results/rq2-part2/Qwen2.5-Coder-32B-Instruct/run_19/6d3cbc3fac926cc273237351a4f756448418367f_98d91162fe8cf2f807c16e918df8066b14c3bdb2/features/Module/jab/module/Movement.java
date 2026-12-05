package jab.module;

import robocode.AdvancedRobot;
import robocode.HitRobotEvent;
import robocode.HitWallEvent;
import robocode.ScannedRobotEvent;
import jab.Module;

public abstract class Movement {
    protected final Module bot;

    public Movement(Module bot) {
        this.bot = bot;
    }

    public abstract void move();

    public void onHitRobot(HitRobotEvent e) {}
    public void onHitWall(HitWallEvent e) {}
    public void onScannedRobot(ScannedRobotEvent e) {}
}