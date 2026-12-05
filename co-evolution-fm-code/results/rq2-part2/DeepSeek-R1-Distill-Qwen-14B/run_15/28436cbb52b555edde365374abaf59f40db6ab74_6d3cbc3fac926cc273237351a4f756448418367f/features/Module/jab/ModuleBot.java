package jab;

import java.util.Map;

import jab.gun.CeaseFireGun;
import jab.gun.MaximumPowerGun;
import jab.gun.MouseClickGun;
import jab.module.Gun;
import jab.radar.MouseRadar;
import jab.radar.SpinningRadar;
import jab.radar.WidthLock;
import jab.radar.SpotlightLock;
import jab.radar.LazyLock;
import jab.radar.FactorLock;
import jab.radar.TheInfinityLockRadar;
import jab.radar.TurnMultiplierLock;
import jab.radar.MouseRadar;
import jab.targeting.*;
import jab.module.BotInfo;
import jab.selectEnemy.*;

public class ModuleBot extends Module {
    public ModuleBot() {
        super();
    }

    public void setBotType() {
        gun = new MaximumPowerGun(this);
        radar = new SpinningRadar(this);
        targetLock = new WidthLock(this);
        movement = new KeyboardMovement(this);
        selectEnemy = new WeakestSelectEnemy(this);
        targeting = new HeadOnTargeting(this);

        // Additional targeting options
        targeting = new LinearTargeting(this);
    }
}