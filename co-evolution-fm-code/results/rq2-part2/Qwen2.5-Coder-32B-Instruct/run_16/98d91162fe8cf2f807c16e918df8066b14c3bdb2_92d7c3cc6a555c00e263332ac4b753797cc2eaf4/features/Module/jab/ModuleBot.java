package jab;

import jab.module.Gun;
import jab.module.Movement;
import jab.module.Radar;
import jab.module.SelectEnemy;
import jab.module.Targeting;
import jab.module.Part;

public class ModuleBot extends Module {

    Targeting selectedTargeting;
    Gun selectedGun;
    Movement selectedMovement;
    Radar selectedRadar;
    SelectEnemy selectedSelectEnemy;
    Part selectedSpecial;

    public ModuleBot() {
        super();
        selectedTargeting = new GuessFactorTargeting(this);
        selectedGun = new DistancePowerGun(this);
        selectedMovement = new CircularRammingMovement(this);
        selectedRadar = new MouseRadar(this);
        selectedSelectEnemy = new LastScannedSelectEnemy(this);
        selectedSpecial = null;
    }

    @Override
    public void run() {
        while (true) {
            radar.scan();
            selectEnemy();
            move();
            gun.fire();
            turnRadarRight(360);
        }
    }

    @Override
    public void selectEnemy() {
        selectedSelectEnemy.select();
    }

    @Override
    public void move() {
        selectedMovement.move();
    }

    @Override
    public void gun() {
        selectedGun.fire();
    }

    @Override
    public void radar() {
        selectedRadar.scan();
    }

    @Override
    public void aim() {
        selectedTargeting.aim();
    }

    @Override
    public void special() {
        if (selectedSpecial != null) {
            selectedSpecial.execute();
        }
    }
}