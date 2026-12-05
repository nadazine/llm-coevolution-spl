package jab;

import jab.module.*;

public class ModuleBot extends Module {
    Radar selectedRadar;
    SelectEnemy selectedSelectEnemy;
    Movement selectedMovement;
    Targeting selectedTargeting;

    public ModuleBot(Radar radar, SelectEnemy selectEnemy, Movement movement, Targeting targeting) {
        this.selectedRadar = radar;
        this.selectedSelectEnemy = selectEnemy;
        this.selectedMovement = movement;
        this.selectedTargeting = targeting;
    }

    // Additional methods and logic can be added here
}