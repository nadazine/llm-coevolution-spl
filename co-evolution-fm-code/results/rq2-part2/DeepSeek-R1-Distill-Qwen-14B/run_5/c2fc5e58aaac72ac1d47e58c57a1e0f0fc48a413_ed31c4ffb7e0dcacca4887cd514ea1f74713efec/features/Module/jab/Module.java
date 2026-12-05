package jab.module;

public class Module {
    public Module() {

    }

    public Module(int team) {
        this.team = team;
    }

    public int team;
    public int id;
    public String name;
    public double x;
    public double y;
    public double heading;
    public double speed;
    public double gunHeading;
    public double radarHeading;
    public double bulletPower;
    public double bulletSpeed;
    public double energy;
    public double lastTime;
    public double nextTime;
    public double targetAngle;
    public double targetDistance;
    public SelectEnemy selectEnemy;
    public Movement movement;
    public Radar radar;
    public Gun gun;
    public BotInfo enemy;
    public java.util.HashMap botsInfo = new java.util.HashMap();
}