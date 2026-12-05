package jab.radar;

import java.util.ArrayList;
import java.util.List;

public class LazyLockRadar extends Radar {

    private List<BotInfo> botsInfo = new ArrayList<>();

    public LazyLockRadar(Module bot) {
        super(bot);
    }

    @Override
    public void update() {
        botsInfo = bot.botsInfo;
    }

    public double getGuessFactor(BotInfo e) {
        // get the guess factor using whatever method you want
        return 0.5;
    }

}