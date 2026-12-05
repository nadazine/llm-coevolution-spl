package jab;

import jab.module.Targeting;
import jab.module.Movement;
import jab.module.SelectEnemy;
import jab.module.Gun;
import jab.module.Radar;
import jab.module.Special;
import jab.module.Part;

public class ModuleBot extends Module {
    private Targeting selectedTargeting;
    private Movement selectedMovement;
    private SelectEnemy selectedSelectEnemy;
    private Gun selectedGun;
    private Radar selectedRadar;
    private Special selectedSpecial;
    private Part selectedPart;

    public ModuleBot(Targeting targeting, Movement movement, SelectEnemy selectEnemy, Gun gun, Radar radar, Special special, Part part) {
        super(targeting, movement, selectEnemy, gun, radar, special, part);
        this.selectedTargeting = targeting;
        this.selectedMovement = movement;
        this.selectedSelectEnemy = selectEnemy;
        this.selectedGun = gun;
        this.selectedRadar = radar;
        this.selectedSpecial = special;
        this.selectedPart = part;
    }

    public ModuleBot() {
        // Default constructor can be modified to initialize with specific features
    }

    public void setTargeting(Targeting targeting) {
        this.selectedTargeting = targeting;
    }

    public void setMovement(Movement movement) {
        this.selectedMovement = movement;
    }

    public void setSelectEnemy(SelectEnemy selectEnemy) {
        this.selectedSelectEnemy = selectEnemy;
    }

    public void setGun(Gun gun) {
        this.selectedGun = gun;
    }

    public void setRadar(Radar radar) {
        this.selectedRadar = radar;
    }

    public void setSpecial(Special special) {
        this.selectedSpecial = special;
    }

    public void setPart(Part part) {
        this.selectedPart = part;
    }
}