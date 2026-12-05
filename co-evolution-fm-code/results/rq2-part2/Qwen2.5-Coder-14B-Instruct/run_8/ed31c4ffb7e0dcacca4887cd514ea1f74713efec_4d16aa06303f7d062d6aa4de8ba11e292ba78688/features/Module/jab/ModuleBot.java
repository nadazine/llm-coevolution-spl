package jab;

public class ModuleBot extends Module {
    Radar radar = null;
    SelectEnemy selectEnemy = null;
    Targeting targeting = null;
    Movement movement = null;
    Gun gun = null;
    // Other fields...

    public ModuleBot() {
        super();
    }

    public void setRadar(Radar radar) {
        this.radar = radar;
    }

    public void setTargeting(Targeting targeting) {
        this.targeting = targeting;
    }

    public void setMovement(Movement movement) {
        this.movement = movement;
    }

    public void setGun(Gun gun) {
        this.gun = gun;
    }
}