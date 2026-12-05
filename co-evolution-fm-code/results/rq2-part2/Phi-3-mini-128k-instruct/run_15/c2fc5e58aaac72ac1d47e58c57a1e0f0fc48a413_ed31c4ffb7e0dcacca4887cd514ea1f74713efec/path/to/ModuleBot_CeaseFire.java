package jab.module;

import jab.module.BotInfo;
import jab.Module;

public class ModuleBotCeaseFire extends Module {
    protected SelectGun ceaseFireGun;

    public ModuleBotCeaseFire(BotInfo bot, SelectGun ceaseFireGun) {
        super(bot);
        this.ceaseFireGun = ceaseFireGun;
    }

    @Override
    protected void playGun(boolean roundStart) {
        ceaseFireGun.play();
    }
}