package jab;

import jab.gun.*;
import jab.module.Module;
import jab.targeting.*;

public class ModuleBot extends Module {

    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Movement movement = new BasicPerpendicularMovement(this);
    Gun gun = new CeaseFireGun(this);
    Targeting targeting = new NoTargeting(this);

    public ModuleBot() {
        super();
        // Initialize other features as needed
    }

    // Additional methods may be required to integrate new features
}