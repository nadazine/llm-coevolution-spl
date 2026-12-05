package jab.selectEnemy;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;

public class StrongestSelectEnemy extends SelectEnemy {

    public StrongestSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
	        Iterator<BotInfo> iterator = bot.getbotsInfo().iterator();
	        double maxHealth = 0;
	        BotInfo selected = null;
		        while (iterator.hasNext()) {
			            BotInfo e = iterator.next();
			            if ((!e.teammate) && e.health > maxHealth) {
				                selected = e;
				                maxHealth = e.health;
		            }
	            }
		        bot.enemy = selected;
        }

    }