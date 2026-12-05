package jab.selectEnemy;

public class LeaderSelectEnemy extends SelectEnemy {
    public LeaderSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        if (bot.teammate != null) {
            bot.enemy = bot.teammate;
        }
    }
}