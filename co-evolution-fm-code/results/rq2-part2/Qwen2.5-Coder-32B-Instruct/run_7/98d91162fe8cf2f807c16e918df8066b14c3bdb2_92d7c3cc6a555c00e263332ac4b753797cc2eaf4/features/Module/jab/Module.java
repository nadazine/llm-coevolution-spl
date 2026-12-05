package jab.module;

import robocode.AdvancedRobot;
import robocode.BulletHitEvent;
import robocode.BulletMissedEvent;
import robocode.ScannedRobotEvent;
import robocode.HitByBulletEvent;
import robocode.HitRobotEvent;
import robocode.HitWallEvent;
import robocode.HitByWallEvent;
import robocode.HittedWallEvent;
import robocode.KeyEvent;
import robocode.PaintEvent;
import robocode.WinEvent;
import robocode.RobotDeathEvent;
import robocode.SkippedTurnEvent;
import robocode.StatusEvent;
import robocode.TeamRobot;
import robocode.WinPoint;
import robocode.WinEvent;
import robocode.WinPoint;
import robocode.util.Utils;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javolution.util.FastList;

public abstract class Module extends AdvancedRobot {

    protected Map<String, BotInfo> botsInfo = new HashMap<>();
    protected BotInfo enemy;
    protected Part[] parts;

    public Module() {
        parts = new Part[] {
                new Movement(this),
                new Radar(this),
                new Gun(this),
                new Targeting(this),
                new SelectEnemy(this)
        };
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent event) {
        BotInfo e = getBotInfo(event);
        e.update(event);
        for (Part part : parts) {
            part.onScannedRobot(event);
        }
    }

    @Override
    public void onRobotDeath(RobotDeathEvent event) {
        BotInfo e = getBotInfo(event.getName());
        if (e != null) {
            botsInfo.remove(event.getName());
        }
        for (Part part : parts) {
            part.onRobotDeath(event);
        }
    }

    @Override
    public void onBulletHit(BulletHitEvent event) {
        for (Part part : parts) {
            part.onBulletHit(event);
        }
    }

    @Override
    public void onBulletMissed(BulletMissedEvent event) {
        for (Part part : parts) {
            part.onBulletMissed(event);
        }
    }

    @Override
    public void onHitRobot(HitRobotEvent event) {
        for (Part part : parts) {
            part.onHitRobot(event);
        }
    }

    @Override
    public void onHitWall(HitWallEvent event) {
        for (Part part : parts) {
            part.onHitWall(event);
        }
    }

    @Override
    public void onHitByBullet(HitByBulletEvent event) {
        for (Part part : parts) {
            part.onHitByBullet(event);
        }
    }

    protected BotInfo getBotInfo(ScannedRobotEvent event) {
        BotInfo e = botsInfo.get(event.getName());
        if (e == null) {
            e = new BotInfo(this, event.getName());
            botsInfo.put(event.getName(), e);
        }
        return e;
    }

    protected BotInfo getBotInfo(String name) {
        return botsInfo.get(name);
    }

    public double x;
    public double y;
    public double heading; 
    public double gunHeading;
    public double radarHeading;
    public double velocity;
    public double bodyHeading;
    public double energy;
    public int numRounds;

    public void doActions() {
        for (Part part : parts) {
            part.doActions();
        }
    }

    @Override
    public void run() {
        while (true) {
            doActions();
            execute();
        }
    }

    @Override
    public void onPaint(Graphics2D g) {
        for (Part part : parts) {
            part.onPaint(g);
        }
    }

    @Override
    public void onSkippedTurn(SkippedTurnEvent e) {
        for (Part part : parts) {
            part.onSkippedTurn(e);
        }
    }

    @Override
    public void onStatus(StatusEvent e) {
        x = e.getX();
        y = e.getY();
        heading = e.getHeadingRadians();
        gunHeading = e.getGunHeadingRadians();
        radarHeading = e.getRadarHeadingRadians();
        velocity = e.getVelocity();
        bodyHeading = e.getBodyHeadingRadians();
        energy = e.getEnergy();
        numRounds = e.getNumRounds();
        for (Part part : parts) {
            part.onStatus(e);
        }
    }
}