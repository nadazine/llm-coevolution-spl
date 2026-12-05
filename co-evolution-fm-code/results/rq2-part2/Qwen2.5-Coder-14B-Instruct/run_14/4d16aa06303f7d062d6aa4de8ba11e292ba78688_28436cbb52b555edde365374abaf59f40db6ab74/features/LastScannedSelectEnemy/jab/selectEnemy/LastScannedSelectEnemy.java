package jab.selectEnemy;
import java.util.Collections;
import java.util.List;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LastScannedSelectEnemy extends SelectEnemy {

    public LastScannedSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        List<BotInfo> enemies = bot.getEnemyList();
        if (!enemies.isEmpty()) {
            BotInfo lastScanned = enemies.get(enemies.size() - 1);
            bot.enemy = lastScanned;
        }
    }

}