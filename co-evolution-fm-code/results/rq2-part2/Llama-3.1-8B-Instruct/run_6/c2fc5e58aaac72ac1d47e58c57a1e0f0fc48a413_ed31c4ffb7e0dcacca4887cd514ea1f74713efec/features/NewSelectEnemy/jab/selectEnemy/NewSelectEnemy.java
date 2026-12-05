package jab.selectEnemy;
import java.util.ArrayList;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;public class StrongestSelectEnemy extends SelectEnemy {
    public StrongestSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        ArrayList<BotInfo> botsInfo= (ArrayList<BotInfo>) bot.botsInfo.values();
        BotInfo selected = null;
        for (BotInfo e : botsInfo) {
            if ((! e.teammate) && (selected == null || selected.health < e.health)) {
                selected = e;
            }
        }
        bot.enemy = selected;
    }

}