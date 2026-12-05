package jab.selectEnemy;

import java.util.List;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LastScannedSelectEnemy extends SelectEnemy {

    public LastScannedSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        List<BotInfo> botList = bot.botsInfo.values().stream()
            .filter(e -> !e.teammate)
            .toList();
        if (!botList.isEmpty()) {
            bot.enemy = botList.get(botList.size() - 1);
        }
    }

}