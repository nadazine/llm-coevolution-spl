package jab.selectEnemy;

import java.awt.geom.Point2D;
import java.util.Iterator;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

/**
 * The class <code>Leader</code> implements a Select Enemy Behavior for a bot 
 *
 * <p><strong>Description</strong></p>
 * 
 * This class allows to select the leader among all the bot's enemies in the battle 
 * If there is no leader to select as enemy then we select the first enemy found in bot.botsinfo
 * 
 * <p>Created on : 13 December 2017</p>
 * 
 * @author	<a href="mailto:cherouana.wiss@gmail.com">Wissem CHEROUANA</a>
 * 
 */


public class LeaderSelectEnemy extends SelectEnemy {

	public LeaderSelectEnemy(Module bot) {
		super(bot);
	}

	public void select() {
		if (bot.getEnemiesLeader()!=null)
			bot.enemy = bot.getEnemiesLeader();
		else
		{
			Iterator<BotInfo> iterator= bot.botsInfo.values().iterator();
			BotInfo selected = null;
			boolean first_selected=false; 
			while (iterator.hasNext() && !first_selected) {
				BotInfo e = iterator.next();
				if ((! e.teammate)) {
					selected = e;
					first_selected= true; 
				}
			}
			bot.enemy = selected;
		}
	}

}
