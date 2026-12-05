package jab.module;

import jab.ModuleBot;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import robocode.HitByBulletEvent;
import robocode.HitRobotEvent;
import robocode.HitWallEvent;
import robocode.RobotDeathEvent;
import robocode.BulletHitRobotEvent;
import robocode.BulletMissedEvent;
import robocode.HitByBulletEvent;
import robocode.BulletHitEvent;
import robocode.DeathEvent;
import robocode.WinEvent;
import robocode.BattleEndedEvent;
import robocode.RoundEndedEvent;
import robocode.RoundStartedEvent;
import robocode.BulletFiredEvent;
import robocode.BulletHitBulletEvent;
import robocode.BulletMissedEvent;
import robocode.TurnCompleteEvent;
import robocode.FireBulletEvent;
import robocode.SkippedTurnEvent;
import robocode.StatusEvent;
import robocode.RobocodeStatistics;
import robocode.VelocityEvent;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

public abstract class Module extends AdvancedRobot {
    public Gun gun;
    public Movement movement;
    public Radar radar;
    public Targeting targeting;
    public SelectEnemy selectEnemy;
    public Special special;
    public Part part;
    public ModuleBot bot;
    public HashMap<String, BotInfo> botsInfo = new HashMap<>();
    public BotInfo enemy;
    public Random random = new Random();
    public double battleFieldWidth;
    public double battleFieldHeight;
    public double x;
    public double y;
    public double heading;
    public double energy;
    public double gunHeading;
    public double radarHeading;
    public double velocity;
    public double turnRate;
    public boolean alive = true;
    public String name;
    public String opponentName;
    public int numRounds;
    public int numWins;

    public Module() {
        // Default constructor
    }

    public abstract void setParts();

    public void run() {
        setParts();
        while (alive) {
            move();
            radarTurn();
            target();
            fire();
            execute();
        }
    }

    public void onScannedRobot(ScannedRobotEvent e) {
        updateEnemy(e);
        selectEnemy.select();
        targeting.select();
    }

    public void onHitByBullet(HitByBulletEvent e) {
        gun.onHitByBullet(e);
    }

    public void onHitRobot(HitRobotEvent e) {
        movement.onHitRobot(e);
    }

    public void onHitWall(HitWallEvent e) {
        movement.onHitWall(e);
    }

    public void onRobotDeath(RobotDeathEvent e) {
        removeEnemy(e.getName());
    }

    public void onBulletHitBullet(BulletHitBulletEvent e) {
        gun.onBulletHitBullet(e);
    }

    public void onBulletHit(BulletHitEvent e) {
        gun.onBulletHit(e);
    }

    public void onBulletMissed(BulletMissedEvent e) {
        gun.onBulletMissed(e);
    }

    public void onDeath(DeathEvent e) {
        alive = false;
    }

    public void onWin(WinEvent e) {
        numWins++;
    }

    public void onBattleEnded(BattleEndedEvent e) {
        // Battle has ended
    }

    public void onRoundEnded(RoundEndedEvent e) {
        // Round has ended
    }

    public void onRoundStarted(RoundStartedEvent e) {
        name = getName();
        battleFieldWidth = getBattleFieldWidth();
        battleFieldHeight = getBattleFieldHeight();
        numRounds = e.getNumRounds();
    }

    public void onBulletFired(BulletFiredEvent e) {
        gun.onBulletFired(e);
    }

    public void onSkippedTurn(SkippedTurnEvent e) {
        // Turn was skipped
    }

    public void onStatus(StatusEvent e) {
        x = e.getX();
        y = e.getY();
        heading = e.getHeading();
        energy = e.getEnergy();
        gunHeading = e.getGunHeading();
        radarHeading = e.getRadarHeading();
        velocity = e.getVelocity();
        turnRate = e.getTurnRate();
    }

    public void onVelocityChanged(VelocityEvent e) {
        velocity = e.getVelocity();
    }

    private void move() {
        movement.move();
    }

    private void radarTurn() {
        radar.radarTurn();
    }

    private void target() {
        targeting.target();
    }

    private void fire() {
        gun.fire();
    }

    private void updateEnemy(ScannedRobotEvent e) {
        double enemyBearing = getHeading() + e.getBearing();
        double enemyX = x + Math.sin(Math.toRadians(enemyBearing)) * e.getDistance();
        double enemyY = y + Math.cos(Math.toRadians(enemyBearing)) * e.getDistance();
        BotInfo enemyBot = botsInfo.getOrDefault(e.getName(), new BotInfo());
        enemyBot.update(e, enemyX, enemyY);
        botsInfo.put(e.getName(), enemyBot);
        enemy = enemyBot;
        opponentName = e.getName();
    }

    private void removeEnemy(String name) {
        botsInfo.remove(name);
        if (enemy != null && enemy.getName().equals(name)) {
            enemy = null;
        }
    }
}