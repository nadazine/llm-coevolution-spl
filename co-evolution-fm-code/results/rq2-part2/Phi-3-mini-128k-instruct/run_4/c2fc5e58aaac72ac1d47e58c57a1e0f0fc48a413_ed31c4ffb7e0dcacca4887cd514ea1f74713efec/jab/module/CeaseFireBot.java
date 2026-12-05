package jab.module;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Gun;

public class CeaseFireBot extends Module {
    Gun ceaseFireGun = new NoFireGun(this);
}