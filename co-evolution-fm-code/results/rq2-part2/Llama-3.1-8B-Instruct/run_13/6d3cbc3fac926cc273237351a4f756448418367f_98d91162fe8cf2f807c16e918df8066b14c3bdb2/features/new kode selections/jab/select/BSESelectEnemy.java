package jab.select;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public abstract class BaseSelectEnemy implements SelectEnemy {

    protected Module bot;

    public void select() {} 

    
    public BaseSelectEnemy(Module bot) {
        this.bot = bot;
    }
}