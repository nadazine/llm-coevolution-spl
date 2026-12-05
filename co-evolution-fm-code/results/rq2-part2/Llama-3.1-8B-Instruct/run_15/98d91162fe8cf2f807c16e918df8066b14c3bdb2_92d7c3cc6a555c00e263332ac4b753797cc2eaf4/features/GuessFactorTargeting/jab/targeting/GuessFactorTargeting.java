package jab.targeting;

public class GuessFactorTargeting implements Targeting {

    @Override
    public void selectEnemy(BotInfo bot, Iterator<BotInfo> botsInfo) {
        double minDistance = Double.MAX_VALUE;
        double minGuessFactor = Double.MAX_VALUE;
        BotInfo selected = null;
        while (botsInfo.hasNext()) {
            BotInfo e = botsInfo.next();
            if ((!e.teammate) && (minDistance > e.distance) && (minGuessFactor > e.guessFactor)) {
                selected = e;
                minDistance = e.distance;
                minGuessFactor = e.guessFactor;
            }
        }
        bot.enemy = selected;
    }
}