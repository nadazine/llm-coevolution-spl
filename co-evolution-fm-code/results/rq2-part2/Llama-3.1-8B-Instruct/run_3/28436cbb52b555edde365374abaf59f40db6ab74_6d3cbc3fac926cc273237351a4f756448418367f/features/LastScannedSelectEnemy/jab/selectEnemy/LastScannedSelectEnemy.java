package jab.selectEnemy;

import robocode.util.Constants;

/**
 * This class represents the Last Scanned Select Enemy feature
 */
public class LastScannedSelectEnemy extends SelectEnemy {

    public LastScannedSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        bot.enemy = bot.getLastScanned();
    }
}