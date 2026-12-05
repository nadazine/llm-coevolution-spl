package jab;

import java.util.ArrayList;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class ModifiedModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public ModifiedModuleBot(Module bot) {
        super(bot);
        setSelectEnemy(bot.getBotConfig().getSelectEnemyModule());
    }

    public void setSelectEnemy(SelectEnemy selectEnemy) {
        if (!(selectEnemy instanceof SpinningRadar) || !(selectEnemy instanceof MouseRadar) ||
            !(selectEnemy instanceof HeadOnTargeting) || !(selectEnemy instanceof LinearTargeting) || !(selectEnemy instanceof MouseTargeting))
            throw new IllegalArgumentException("Invalid feature for Radar, Targeting, Movement, and SelectEnemy");
        DefaultModule defaultModule = new DefaultModule(this);
        defaultModule.handlers.put(SelectHandler.ANY, selectEnemy);
        super.setSelectModule(defaultModule);
        this.selectedSelectEnemy = selectEnemy;
    }

    @Override
    public void select() {
        if (selectedSelectEnemy instanceof NoFireGun) return; // No fire option removed in the feature model diff
        super.select();
    }

    public void attack(BotInfo selectedEnemy) {
        super.attack();
        if (selectedEnemy != null) selectedEnemy.setAttacker(this);
    }
}

// associated 'Module' and 'DefaultModule' classes remain same, as Radar implementations are not modified by class level