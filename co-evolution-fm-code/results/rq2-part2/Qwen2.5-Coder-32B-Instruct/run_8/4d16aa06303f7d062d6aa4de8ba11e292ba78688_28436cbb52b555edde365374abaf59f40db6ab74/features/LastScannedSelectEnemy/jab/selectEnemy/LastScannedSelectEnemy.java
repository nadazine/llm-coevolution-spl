package jab.selectEnemy;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LastScannedSelectEnemy extends SelectEnemy {
    public LastScannedSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        // Logic to select the last scanned enemy
        if (!bot.lastScannedEnemy.isTeammate()) {
            bot.enemy = bot.lastScannedEnemy;
        }
    }
}