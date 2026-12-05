package jab.selectEnemy;

public class LastScannedSelectEnemy extends SelectEnemy {
    public LastScannedSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        for (BotInfo e : bot.history.values()) {
            if (!e.teammate) {
                bot.enemy = e;
                break;
            }
        }
    }
}