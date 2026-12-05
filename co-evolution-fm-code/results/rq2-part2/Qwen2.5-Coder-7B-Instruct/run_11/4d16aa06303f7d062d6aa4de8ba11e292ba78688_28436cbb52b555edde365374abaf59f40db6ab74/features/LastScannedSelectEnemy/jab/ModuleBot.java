package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new LastScannedSelectEnemy(this);
}