package jab;

import jab.module.Module;
import jab.module.Radar;
import jab.module.SelectEnemy;
import jab.module.Targeting;
import jab.module.Movement;
import jab.module.Part;
import jab.module.BulletInfo;
import jab.module.BotInfo;
import jab.module.BulletInfoEnemy;
import jab.module.Gun;
import jab.module.Special;

import jab.radar.*;
import jab.selectEnemy.*;
import jab.targeting.*;
import jab.gun.*;
import jab.movement.*;

public class ModuleBot extends Module {

    Radar radar = new FactorLock(this);
    SelectEnemy selectEnemy = new LastScannedSelectEnemy(this);
    Targeting targeting = new PredictiveTargeting(this);
    Movement movement = new BasicRandomMovement(this);
    Gun gun = new MaximumPowerGun(this);
    Special special = new Special(this);

    public ModuleBot() {
        super();
    }

    @Override
    public void run() {
        while (true) {
            radar.scan();
            selectEnemy.select();
            targeting._target();
            gun.fire();
            movement.move();
            execute();
        }
    }

}