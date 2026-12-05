package jab;

import jab.gun.Gun;
import jab.gun.PowerAccordingToEnemyEnergyGun;
import jab.movement.Movement;
import jab.module.Module;
import jab.radar.Radar;
import jab.selectEnemy.SelectEnemy;
import jab.special.Special;
import jab.targeting.Targeting;
import jab.targeting.CircularTargeting;

public class ModuleBot extends Module {

    Targeting selectedTargeting = new CircularTargeting(this);
    Gun selectedGun = new PowerAccordingToEnemyEnergyGun(this);
    Movement selectedMovement = new BasicWallsMovement(this);
    Radar selectedRadar = new SpotlightLock(this);
    SelectEnemy selectedSelectEnemy = new StrongestSelectEnemy(this);
    Special selectedSpecial;

    public ModuleBot() {
        super();
    }
}