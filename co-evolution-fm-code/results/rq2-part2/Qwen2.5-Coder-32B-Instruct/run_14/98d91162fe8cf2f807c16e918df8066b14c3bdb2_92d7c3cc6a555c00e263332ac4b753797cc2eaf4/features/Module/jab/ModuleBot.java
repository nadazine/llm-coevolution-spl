package jab;

import jab.module.Gun;
import jab.module.Targeting;
import jab.module.Movement;
import jab.module.Radar;
import jab.module.SelectEnemy;
import jab.module.Module;
import jab.module.Special;
import jab.module.BotInfo;
import jab.module.Part;
import jab.gun.*;
import jab.targeting.*;
import jab.movement.*;
import jab.radar.*;
import jab.selectEnemy.*;
import jab.special.*;

public class ModuleBot extends Module {
    Gun selectedGun;
    Targeting selectedTargeting;
    Movement selectedMovement;
    Radar selectedRadar;
    SelectEnemy selectedSelectEnemy;
    Special selectedSpecial;

    public ModuleBot() {
        selectedGun = new PowerAccordingToEnemyEnergyGun(botInfo);
        selectedTargeting = new GuessFactorTargeting(botInfo);
        selectedMovement = new BasicPerpendicularMovement(botInfo);
        selectedRadar = new FancyRadar(botInfo);
        selectedSelectEnemy = new LastScannedSelectEnemy(botInfo);
        selectedSpecial = new NoSpecial(botInfo);
    }
}