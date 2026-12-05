package jab;

import jab.module.Module;
import jab.module.Radar;
import jab.module.Targeting;
import jab.module.Movement;
import jab.module.SelectEnemy;
import jab.module.Gun;
import jab.radar.MouseRadar;
import jab.radar.SpinningRadar;
import jab.targeting.HeadOnTargeting;
import jab.targeting.LinearTargeting;
import jab.targeting.MouseTargeting;
import jab.movement.KeyboardMovement;
// Moved from jab.movement.QuietMovement to jab.movement.NoMovement
import jab.movement.NoMovement;
import jab.selectEnemy.ClosestSelectEnemy;
import jab.selectEnemy.StrongestSelectEnemy;
import jab.selectEnemy.WeakestSelectEnemy;
import jab.gun.MaximumPowerGun;
// Moved from jab.gun.NoFireGun to jab.gun.CeaseFireGun
import jab.gun.CeaseFireGun;
import jab.gun.MouseClickGun;

public class ModuleBot extends Module {
    private Radar radar;
    private Targeting targeting;
    private Movement movement;
    private SelectEnemy selectEnemy;
    private Gun gun;

    public ModuleBot() {
        // Example initialization with SpinningRadar, LinearTargeting, NoMovement, WeakestSelectEnemy, and CeaseFireGun
        radar = new SpinningRadar(this);
        targeting = new LinearTargeting(this);
        movement = new NoMovement(this);
        selectEnemy = new WeakestSelectEnemy(this);
        gun = new CeaseFireGun(this);
    }

    public void run() {
        // Main loop
        while (true) {
            movement.move();
            radar.scan();
            selectEnemy.select();
            targeting.aim();
            gun.fire();
            execute();
        }
    }
}