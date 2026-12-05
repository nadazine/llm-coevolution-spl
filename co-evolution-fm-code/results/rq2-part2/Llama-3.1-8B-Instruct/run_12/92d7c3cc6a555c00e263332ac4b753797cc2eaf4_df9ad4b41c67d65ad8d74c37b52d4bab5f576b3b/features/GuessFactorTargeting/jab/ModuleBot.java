package jab;

class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public ModuleBot() {
        selectedSelectEnemy = new GuessFactorSelectEnemy(this);
    }

    public class GuessFactorSelectEnemy extends SelectEnemy {
        
        public GuessFactorSelectEnemy(Module bot) {
            super(bot);
        }

        public void select() {
            // Query the property file for information about the movement and gun instances to enable
            // and disable the GuessFactorSelectEnemy
            double minFactor =  Double.MAX_VALUE;
            BotInfo selected = null;
            for (BotInfo e : bot.botsInfo.values()) {
                if (e.teammate) continue;
                if (minFactor > e.factor && e.energy > e.gunPower) {
                    selected = e;
                    minFactor = e.factor;
                }
            }
            bot.enemy = selected;
        }
    }
}