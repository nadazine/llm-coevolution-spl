package jab;

import jab.module.SelectEnemy;
import jab.module.Targeting;
import jab.module.BotInfo;

public class ModuleBot extends Module {

    private SelectEnemy selectedSelectEnemy;
    private Targeting targetTargeting;

    public ModuleBot() {
        selectedSelectEnemy = new LastScannedSelectEnemy(this);
        targetTargeting = new MouseTargeting(this);
    }
}