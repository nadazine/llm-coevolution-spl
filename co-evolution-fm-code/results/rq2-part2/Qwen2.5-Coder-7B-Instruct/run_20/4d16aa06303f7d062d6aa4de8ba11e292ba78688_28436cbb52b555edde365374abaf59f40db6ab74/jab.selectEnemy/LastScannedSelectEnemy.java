package jab.selectEnemy;
import jab.module.BulletInfoEnemy;
import jab.module.Module;
import jab.module.SelectEnemy;

class LastScannedSelectEnemy implements SelectEnemy {

    private Module bot;
    private BotInfoEnemy lastScannedEnemy;

    public LastScannedSelectEnemy(Module bot) {
        this.bot = bot;
    }

    public void select() {
        bot.enemy = lastScannedEnemy;
    }

    public void update(BulletInfoEnemy bullet) {
        lastScannedEnemy = bullet.target;
    }
}