package jab.selectEnemy;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class LeaderSelectEnemy extends SelectEnemy {

    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        Baton bestBaton = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((! e.teammate) && bestBaton == null || e.baton > bestBaton.baton) {
                bestBaton = new Baton(e.baton, e); 
            }
        }
        bot.enemy = bestBaton.getBotInfo();
    }

    public class Baton {
        public double baton;
        public BotInfo botInfo;

        public Baton(double baton, BotInfo botInfo) {
            this.baton = baton;
            this.botInfo = botInfo;
        }

        public Batons getBaton() {
            return this.baton;
        }

        public BotInfo getBotInfo() {
            return this.botInfo;
        }

    }

}