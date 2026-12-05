package jab.selectEnemy;

public class WeakestSelectEnemy extends SelectEnemy {

    public WeakestSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        bot.enemy = bot.botsInfo.values().stream().filter(x->! x.teammate).min((x, y) -> x.health-y.health).orElse(null);
    }

}