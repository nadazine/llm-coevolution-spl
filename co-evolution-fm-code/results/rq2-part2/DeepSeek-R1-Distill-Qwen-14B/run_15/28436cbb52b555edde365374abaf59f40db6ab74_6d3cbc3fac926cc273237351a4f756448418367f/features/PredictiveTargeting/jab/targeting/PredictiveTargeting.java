package jab.targeting;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class PredictiveTargeting extends Targeting {
    private Module bot;
    private Map<String, Double> predictedPositions;

    public PredictiveTargeting(Module bot) {
        super(bot);
        this.bot = bot;
        predictedPositions = new HashMap<>();
    }

    public void setPredictedPosition(String botID, double position) {
        predictedPositions.put(botID, position);
    }

    public void calculate() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo closest = null;
        double closestDistance = Double.MAX_VALUE;

        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate && predictedPositions.containsKey(e.ID)) {
                double distance = predictedPositions.get(e.ID);
                if (distance < closestDistance) {
                    closest = e;
                    closestDistance = distance;
                }
            }
        }

        if (closest != null) {
            bot.enemy = closest;
        }
    }
}