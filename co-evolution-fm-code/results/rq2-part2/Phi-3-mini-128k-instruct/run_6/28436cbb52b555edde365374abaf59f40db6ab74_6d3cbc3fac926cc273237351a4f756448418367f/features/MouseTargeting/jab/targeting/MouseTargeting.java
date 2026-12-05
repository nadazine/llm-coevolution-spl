package jab.targeting;

import jab.module.Bot;
import jab.module.SelectEnemy;
import jab.module.Gun;
import jab.radar.Radar;
import jab.targeting.Targeting;

public class MouseTargeting extends SelectEnemy implements Targeting {
    private Radar radar;

    @Override
    public void collectBullets() {
        // Existing logic
    }

    @Override
    public void elevationExperimentation() {
        // Existing logic
    }

    @Override
    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        Double minDistance = Double.MAX_VALUE;
        BotInfo selected = null;

        // Logic for selecting the closest enemy with distance less than threshold
        
        bot.defense.setEnemy(selected);
    }
}