package jab.module;

import jab.module.BotInfo;
import jab.Module;
import jab.selectEnemy.SelectEnemy; // Assuming the file is located in the 'jab/module' package

public class ModuleBotSelectEnemy extends Module {
    protected SelectEnemy selectEnemy;

    public ModuleBotSelectEnemy(BotInfo bot) {
        super(bot);
        selectEnemy = new ClosestSelectEnemy(this);
    }

    // Additional methods and functionalities specific to 'SelectEnemy' can be added here.
}