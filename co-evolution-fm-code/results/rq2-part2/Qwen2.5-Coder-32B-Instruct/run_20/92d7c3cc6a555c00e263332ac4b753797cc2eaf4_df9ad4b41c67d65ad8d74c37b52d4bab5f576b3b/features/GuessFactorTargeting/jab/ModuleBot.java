package jab;

import jab.module.Gun;
import jab.module.Module;
import jab.module.Movement;
import jab.module.Radar;
import jab.module.SelectEnemy;
import jab.module.Special;
import jab.module.Targeting;
import jab.targeting.GuessFactorTargeting;

public class ModuleBot extends Module {

    Targeting selectedTargeting = new GuessFactorTargeting(this);
    Movement selectedMovement;
    Gun selectedGun;
    Radar selectedRadar;
    SelectEnemy selectedSelectEnemy;
    Special selectedSpecial;

    public ModuleBot() {
        super();
        initParts();
    }

    @Override
    public void initParts() {
        selectedMovement = new NoMovement(this);
        selectedGun = new MaximumPowerGun(this);
        selectedRadar = new LazyLock(this);
        selectedSelectEnemy = new StrongestSelectEnemy(this);
        selectedSpecial = new NoSpecial(this);
    }
}