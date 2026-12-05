package jab.selectEnemy;

public class ModuleBot_LeaderSelectEnemy extends Module {
    // New feature implementation for LeaderSelectEnemy
    // Code will be similar to ClosestSelectEnemy with necessary modifications
    // to follow LeaderSelectEnemy logic based on the new feature model diff.
    private LeaderSelectEnemy selectedSelectEnemy = new LeaderSelectEnemy(this);
    
    public ModuleBot_LeaderSelectEnemy(Module bot) {
        super(bot);
    }
    
    public void load() {
        // Load logic specific to LeaderSelectEnemy
    }
    
    public void select() {
        // Implementation for selecting a leader enemy
    }

    public BotInfo getSelectedEnemy() {
        return selectedSelectEnemy.getEnemy();
    }
}