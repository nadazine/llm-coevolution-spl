package jab;

import jab.module.*;
import robocode.Robot;

public class ModuleBot extends Robot implements Module {

    private Gun gun = new MaximumPowerGun(this);
    private Movement movement = new NoMovement(this);
    private Radar radar = new MouseRadar(this);
    private SelectEnemy selectEnemy = new LastScannedSelectEnemy(this);
    private Targeting targeting;

    public void run() {
        // Setup bot parts
        targeting = new HeadOnTargeting(this);

        // Initialization
        initializeBot();

        // Main loop
        while (true) {
            execute();
        }
    }

    private void initializeBot() {
        // Initialize specific parts
        radar.start();
        selectEnemy.start();
        targeting.start();
        movement.start();
        gun.start();

        // Set the bot's colors, name, etc.
        setBodyColor(getBotInfo().bodyColor);
        setGunColor(getBotInfo().gunColor);
        setRadarColor(getBotInfo().radarColor);
        setBulletColor(getBotInfo().bulletColor);
        setScanColor(getBotInfo().scanColor);
    }

    public void onScannedRobot(robocode.ScannedRobotEvent e) {
        radar.process(e);
        selectEnemy.process(e);
    }

    public void onHitByBullet(robocode.HitByBulletEvent e) {
        gun.process(e);
        movement.process(e);
    }

    public void onHitRobot(robocode.HitRobotEvent e) {
        movement.process(e);
    }

    public void onHitWall(robocode.HitWallEvent e) {
        movement.process(e);
    }

    public void onRobotDeath(robocode.RobotDeathEvent e) {
        selectEnemy.process(e);
    }

    public void onWin(robocode.WinEvent e) {}
    public void onDeath(robocode.DeathEvent e) {}
    public void onBattleEnded(robocode.BattleEndedEvent e) {}
    public void onBulletHit(robocode.BulletHitEvent e) {}
    public void onBulletHitBullet(robocode.BulletHitBulletEvent e) {}
    public void onBulletMissed(robocode.BulletMissedEvent e) {}
    public void onRoundEnded(robocode.RoundEndedEvent e) {}
    public void onRoundStarted(robocode.RoundStartedEvent e) {}
    public void onSkippedTurn(robocode.SkippedTurnEvent e) {}

    @Override
    public Gun getGun() {
        return gun;
    }

    @Override
    public Movement getMovement() {
        return movement;
    }

    @Override
    public Radar getRadar() {
        return radar;
    }

    @Override
    public SelectEnemy getSelectEnemy() {
        return selectEnemy;
    }

    @Override
    public Targeting getTargeting() {
        return targeting;
    }

    @Override
    public BotInfo getBotInfo() {
        return new BotInfo();
    }

    @Override
    public BulletInfo getBulletInfo() {
        return new BulletInfo();
    }

    @Override
    public BulletInfoEnemy getBulletInfoEnemy() {
        return new BulletInfoEnemy();
    }

    @Override
    public Part getPart(String partName) {
        switch (partName) {
            case "Gun":
                return gun;
            case "Movement":
                return movement;
            case "Radar":
                return radar;
            case "SelectEnemy":
                return selectEnemy;
            case "Targeting":
                return targeting;
            default:
                return null;
        }
    }

    @Override
    public void setPart(String partName, Part part) {
        switch (partName) {
            case "Gun":
                this.gun = (Gun) part;
                break;
            case "Movement":
                this.movement = (Movement) part;
                break;
            case "Radar":
                this.radar = (Radar) part;
                break;
            case "SelectEnemy":
                this.selectEnemy = (SelectEnemy) part;
                break;
            case "Targeting":
                this.targeting = (Targeting) part;
                break;
        }
    }
}