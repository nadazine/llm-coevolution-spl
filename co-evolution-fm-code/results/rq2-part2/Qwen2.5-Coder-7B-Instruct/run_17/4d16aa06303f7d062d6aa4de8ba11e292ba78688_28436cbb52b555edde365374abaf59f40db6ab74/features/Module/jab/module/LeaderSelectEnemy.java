package jab.module;

public class LeaderSelectEnemy implements SelectEnemy {
    private Module bot;

    public LeaderSelectEnemy(Module bot) {
        this.bot = bot;
    }

    public void select() {
        BotInfo leader = null;
        for (BotInfo botInfo : bot.botsInfo.values()) {
            if (botInfo.isLeader()) {
                leader = botInfo;
                break;
            }
        }
        if (leader != null) {
            bot.enemy = leader;
        }
    }

    @Override
    public String toString() {
        return "LeaderSelectEnemy";
    }
}