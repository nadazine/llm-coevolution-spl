package jab.selectEnemy;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;\n\npclose class StrongestSelectEnemy extends SelectEnemy {\n\n	public StrongestSelectEnemy(Module bot) {\n\t	super(bot);\n\n	}
\n	public void select() {\n\t	Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();\n\t	double maxDistance = Double.MIN_VALUE;\n\t	BotInfo selected = null;\n\t	while (iterator.hasNext()) {\n\t		BotInfo e = iterator.next();\n\t	tif ((! e.teammate) && maxDistance < e.distance) {\n\t			selected = e;\n\t			maxDistance = e.distance;\n\t		} 
\t	}\n\t	bot.enemy = selected;\n\t}
\n}