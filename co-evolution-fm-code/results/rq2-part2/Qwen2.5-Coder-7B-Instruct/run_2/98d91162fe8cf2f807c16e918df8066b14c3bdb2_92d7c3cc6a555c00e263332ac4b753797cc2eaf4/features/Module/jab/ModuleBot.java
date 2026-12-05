package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;
import jab.module.Targeting;
import jab.module.Gun;
import jab.targeting.GuessFactorTargeting;
import jab.gun.MouseClickGun;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;
    Targeting targeting;
    Gun gun;

    public ModuleBot() {
        selectedSelectEnemy = new ClosestSelectEnemy(this);
        targeting = new GuessFactorTargeting(this);
        gun = new MouseClickGun(this);
    }

    public void select() {
        selectedSelectEnemy.select();
    }

    public void target() {
        targeting.target();
    }

    public void shoot() {
        gun.shoot();
    }
}