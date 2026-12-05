package jab.selectEnemy;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class SelectEnemy extends Module {

    Module selectedModule;
    
    public SelectEnemy(Module bot) {
        super(bot);
        this.selectedModule = new ClosestSelectEnemy(this);
    }
}