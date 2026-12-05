{"package jab.module;
import jab.module.BotInfo;
import jab.module.Movement;
import jab.module.Radar;
import jab.module.SelectEnemy;
import jab.module.Targeting;

public abstract class Module {

    public Module() {}

    public ModuleBot bot;

    public abstract void initBotsInfo();
    public abstract void initGun();
    public abstract void updateBotsInfo();
    public abstract void updateGun();

    protected void setSelectedEnemy(BotInfo selected) {}
    public void updateTargeting() {}
}