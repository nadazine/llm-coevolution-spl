package jab.selectEnemy;
import java.util.Map;
import java.util.TimerTask;

public class LastScannedSelectEnemy extends SelectEnemy {
    private BotInfo lastScanned;

    public LastScannedSelectEnemy(Module bot) {
        super(bot);
        bot.setLastScannedEnemyListener(new LastScannedEnemyListener());
    }

    public void select() {
        if (lastScanned != null && !lastScanned.teammate) {
            bot.enemy = lastScanned;
        }
    }

    private class LastScannedEnemyListener implements Module.LastScannedEnemyListener {
        public void lastScannedEnemy(BotInfo enemy) {
            lastScanned = enemy;
        }
    }
}