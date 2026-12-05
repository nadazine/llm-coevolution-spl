package jab.selectEnemy;

import java.util.Iterator;

import jab.module.BotInfo;
import jab.module.Module;

public class WeakestSelectEnemy extends SelectEnemy {

    public WeakestSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
	    Iterator<BotInfo> iterator = bot.getbotsInfo().iterator();
	    double minHealth = Double.MAX_VALUE;
    	BotInfo selected = null;
	    while (iterator.hasNext()) {
		    BotInfo e = iterator.next();
		    if ((!e.teammate) && e.health < minHealth) {
             selected = e;
             minHealth = e.health;
             }
		    bot.enemy = selected;
	    }
	    }
	    }