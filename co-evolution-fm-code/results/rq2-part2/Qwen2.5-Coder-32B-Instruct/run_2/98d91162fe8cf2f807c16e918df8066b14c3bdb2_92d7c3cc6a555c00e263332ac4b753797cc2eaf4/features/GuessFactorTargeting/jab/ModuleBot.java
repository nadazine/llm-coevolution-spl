package jab;

import jab.gun.Gun;
import jab.movement.Movement;
import jab.module.Module;
import jab.radar.Radar;
import jab.selectEnemy.SelectEnemy;
import jab.special.Special;
import jab.targeting.Targeting;
import jab.targeting.GuessFactorTargeting;

public class ModuleBot extends Module {

    Targeting selectedTargeting = new GuessFactorTargeting(this);
    Gun selectedGun = new PowerAccordingToEnergyGun(this);
    Movement selectedMovement = new BasicWallsMovement(this);
    Radar selectedRadar = new SpotlightLock(this);
    SelectEnemy selectedSelectEnemy = new StrongestSelectEnemy(this);
    Special selectedSpecial;

    public ModuleBot() {
        super();
    }
}