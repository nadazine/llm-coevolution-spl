package jab.selectEnemy;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class StringSelectEnemy extends SelectEnemy {

    public StringSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator= bot.botsInfo.values().iterator();
        String selected = null;
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if ((! e.teammate) ) {
                if(selected == null){
                    selected = e.name;
                }else{
                    if (e.name.compareTo(selected) < 0){
                        selected = e.name;
                    }
                }
            }
        }
        bot.enemy = selected;
    }

}