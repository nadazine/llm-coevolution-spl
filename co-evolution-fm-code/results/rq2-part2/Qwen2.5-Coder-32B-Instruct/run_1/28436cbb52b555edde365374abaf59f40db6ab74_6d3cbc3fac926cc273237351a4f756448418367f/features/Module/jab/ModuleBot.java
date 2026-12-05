package jab;

import jab.module.Gun;
import jab.module.Module;
import jab.module.Movement;
import jab.module.Part;
import jab.module.Radar;
import jab.module.SelectEnemy;
import jab.module.Special;
import jab.module.Targeting;

public class ModuleBot extends Module {
    Gun gun;
    Movement movement;
    Radar radar;
    Targeting targeting;
    SelectEnemy selectEnemy;
    Special special;
    Part[] parts;

    public ModuleBot() {
        gun = new jab.gun.DefaultGun(this);
        movement = new jab.movement.DefaultMovement(this);
        radar = new jab.radar.DefaultRadar(this);
        targeting = new jab.targeting.DefaultTargeting(this);
        selectEnemy = new jab.selectEnemy.DefaultSelectEnemy(this);
        special = new jab.special.DefaultSpecial(this);
        parts = new Part[] {
            gun,
            movement,
            radar,
            targeting,
            selectEnemy,
            special
        };
    }

    // Other methods remain unchanged.

    public void setTargeting(Targeting targeting) {
        this.targeting = targeting;
    }

    // Getters and setters
}