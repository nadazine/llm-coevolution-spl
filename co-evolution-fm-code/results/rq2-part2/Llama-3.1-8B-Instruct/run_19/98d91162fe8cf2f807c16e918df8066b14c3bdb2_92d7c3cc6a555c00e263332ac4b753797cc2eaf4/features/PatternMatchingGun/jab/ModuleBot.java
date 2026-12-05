package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;
import jab.module.Targeting;

public class ModuleBot extends Module {
    Targeting selectedTargeting = new GuessTargeting(this);

}