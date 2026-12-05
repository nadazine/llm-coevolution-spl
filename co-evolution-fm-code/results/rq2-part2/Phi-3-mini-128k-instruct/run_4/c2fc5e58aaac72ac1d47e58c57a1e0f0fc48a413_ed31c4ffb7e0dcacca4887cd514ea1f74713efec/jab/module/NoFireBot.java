package jab.module;

import jab.module.BotInfo;
import jab.module.Module;

public class NoFireBot extends Module {
    Gun noFireGun = new CeaseFireGun(this);
}