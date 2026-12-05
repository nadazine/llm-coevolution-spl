package jab.selectEnemy;
import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;

public class SelectStrategy extends SelectEnemy {
    final int N = 10;
    private BotInfo[] bots;
    {
        bots = new BotInfo[N];
    }

    public SelectStrategy(Module bot) {

        super(bot);
    }

    public void select() {
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        int i = 0;
        while (iterator.hasNext()) {
            bots[i++] = iterator.next();
        }
        Arrays.sort(bots);
        bot.enemy = bots[N / 2];
    }

}