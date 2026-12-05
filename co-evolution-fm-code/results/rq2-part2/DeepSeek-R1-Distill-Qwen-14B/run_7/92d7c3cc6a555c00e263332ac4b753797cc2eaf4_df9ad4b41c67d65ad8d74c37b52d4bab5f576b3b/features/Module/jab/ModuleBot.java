package jab;

import jab.module.Gun;
import jab.module.Movement;
import jab.module.Radar;
import jab.module.SelectEnemy;

public class ModuleBot extends Module {
    Gun selectedGun;
    Movement selectedMovement;
    Radar selectedRadar;
    SelectEnemy selectedSelectEnemy;

    public ModuleBot() {
        selectedGun = (Gun) Class.forName("features." + specialFeature + "/jab/gun/" + specialFeature).getDeclaredConstructor(this.getClass()).newInstance(this);
        selectedMovement = (Movement) Class.forName("features." + specialFeature + "/jab/movement/" + specialFeature).getDeclaredConstructor(this.getClass()).newInstance(this);
        selectedRadar = (Radar) Class.forName("features." + specialFeature + "/jab/radar/" + specialFeature).getDeclaredConstructor(this.getClass()).newInstance(this);
        selectedSelectEnemy = (SelectEnemy) Class.forName("features." + specialFeature + "/jab/selectEnemy/" + specialFeature).getDeclaredConstructor(this.getClass()).newInstance(this);
    }
}