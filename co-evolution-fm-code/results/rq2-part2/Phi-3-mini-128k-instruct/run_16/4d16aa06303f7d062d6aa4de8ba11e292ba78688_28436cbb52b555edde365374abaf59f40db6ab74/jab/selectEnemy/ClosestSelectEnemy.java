package jab.selectEnemy;

// Note: This class is marked for removal as per the project evolution.
public class ClosestSelectEnemy extends SelectEnemy {

    // Code remains mostly intact with logic tailored to select the closest enemy

    public ClosestSelectEnemy(Module bot) {
        super(bot);
    }

    public void select() {
        // Implementation for selecting the closest enemy
    }

    public BotInfo getSelectedEnemy() {
        return bot.enemy;
    }
}