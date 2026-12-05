package jab.selectEnemy;
public class StrongestSelectEnemy extends SelectEnemy {
    public StrongestSelectEnemy(Module bot) {
        super(bot);
    }

    @Override
    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        BotInfo strongest = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((e.score >= bot.score) || strongest == null) {
                strongest = e;
            }
        }
        if (strongest != null) {
            bot.enemy = strongest;
        }
        super.select();
    }
}