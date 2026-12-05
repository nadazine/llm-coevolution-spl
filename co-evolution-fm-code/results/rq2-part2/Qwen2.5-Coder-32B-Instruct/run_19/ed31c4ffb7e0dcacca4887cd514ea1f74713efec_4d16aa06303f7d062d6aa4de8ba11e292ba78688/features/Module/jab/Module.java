package jab.module;

import robocode.AdvancedRobot;
import robocode.BulletHitBulletEvent;
import robocode.BulletHitEvent;
import robocode.BulletMissedEvent;
import robocode.HitByBulletEvent;
import robocode.HitRobotEvent;
import robocode.HitWallEvent;
import robocode.ScannedRobotEvent;

public abstract class Module extends AdvancedRobot {

  protected Radar radar;
  protected Movement movement;
  protected Targeting targeting;
  protected SelectEnemy selectEnemy;
  protected Gun gun;
  protected Special special;
  protected BotInfo me;
  protected BotInfo enemy;
  protected java.util.Map<String, BotInfo> botsInfo;

  public Module() {
    radar = new SpinningRadar(this); // Default radar
    movement = new NoMovement(this);
    targeting = new LinearTargeting(this);
    selectEnemy = new ClosestSelectEnemy(this);
    gun = new CeaseFireGun(this);
    botsInfo = new java.util.HashMap<String, BotInfo>();
  }

  public void run() {
    me = new BotInfo(getName(), getX(), getY(), getHeadingRadians());

    while (true) {
      radar.execute();
      movement.execute();
      targeting.execute();
      gun.execute();
      special.execute();
      execute();
    }
  }

  public void onScannedRobot(ScannedRobotEvent e) {
    double absoluteBearing = getHeadingRadians() + e.getBearingRadians();
    double lateralVelocity = e.getVelocity() * Math.sin(e.getHeadingRadians() - absoluteBearing);

    double enemyX = getX() + e.getDistance() * Math.sin(absoluteBearing);
    double enemyY = getY() + e.getDistance() * Math.cos(absoluteBearing);
    enemy = botsInfo.get(e.getName());
    if (enemy == null) {
      enemy = new BotInfo(e.getName(), enemyX, enemyY, absoluteBearing - e.getHeadingRadians());
      botsInfo.put(e.getName(), enemy);
    }

    double prevEnergy = enemy.energy;
    enemy.energy = e.getEnergy();
    double changeInX = enemyX - enemy.x;
    double changeInY = enemyY - enemy.y;
    enemy.x = enemyX;
    enemy.y = enemyY;
    enemy.heading = absoluteBearing - e.getHeadingRadians();
    enemy.energyDelta = prevEnergy - enemy.energy;
    enemy.distance = e.getDistance();
    enemy.velocity = e.getVelocity();
    enemy_LATV = lateralVelocity;

    if (selectEnemy != null)
      selectEnemy.select();
  }

  // Other robot event handlers...
}