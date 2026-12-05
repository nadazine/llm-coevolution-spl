package jab.selectEnemy;

import java.util.HashMap;
import java.util.Map;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LastScannedSelectEnemy extends SelectEnemy {

    private Map<BattleInfo, BattleInfo> lastScannedMap = new HashMap<>();

    public LastScannedSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo selected = null;
        
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!lastScannedMap.containsKey(e)) {
                selected = e;
                lastScannedMap.put(e.battleInfo, e.battleInfo);
            } else if (
                Math.abs(e.battleInfo.distance - e.lastBattleInfo.distance) < 
                Math.abs(lastScannedMap.get(e).battleInfo.distance - lastScannedMap.computeIfAbsent(e, k -> new BattleInfo()).battleInfo.distance)) {
                selected = e;
                lastScannedMap.put(e, e.battleInfo);
            }
        }
        bot.enemy = selected;
    }
}