package jab;

import jab.module.BulletInfo;
import jab.module.BulletInfoEnemy;
import jab.module.Gun;
import jab.module.Module;
import jab.module.Movement;
import jab.module.Part;
import jab.module.Radar;
import jab.module.SelectEnemy;
import jab.module.Special;
import jab.module.Targeting;

public class Module {
    public Radar radar;
    public Movement movement;
    public Gun gun;
    public SelectEnemy selectEnemy;
    public Targeting targeting;
    public Special special;
    public BulletInfo bot;
    public double gunCoolingRate;
    public double radarCoolingRate;
    public double guessFactor;
    public double enemyDetectionRange;

    public Module() {
        this.radar = new Radar(this);
        this.movement = new MoveForwardOnly(this);
        this.gun = new MaximumPowerGun(this);
        this.selectEnemy = new ClosestSelectEnemy(this);
        this.targeting = new GuessFactorTargeting(this);
        this.special = new DefensiveSpecial(this);
        this.botsInfo = new HashMap<>();
    }

    public void setBot(BulletInfo bot) {
        this.bot = bot;
    }

    public void update() {
        radar.update();
        movement.update();
        gun.update();
        selectEnemy.select();
        targeting.target();
        special.update();
    }

    public void pew() {
        // Logic to shoot a bullet
    }
}