public class FireWhenEnemyCloseGun extends Gun {

    public FireWhenEnemyCloseGun(Module module) {
        super(module);
    }

    @Override
    public void select(BotInfo botInfo, float time) {
        BotInfo closestEnemy = closestEnemy(botInfo);
        if (isEnemyClose(closestEnemy)) {
            fire();
        }
    }
    
    private BotInfo closestEnemy(BotInfo botInfo) {
        // Logic to find the closest enemy
        return botInfo; // Placeholder
    }

    private boolean isEnemyClose(BotInfo enemy) {
        // Logic to determine if the enemy is close enough to be fired at
        return false; // Placeholder
    }

    private void fire() {
        // Logic to fire the gun
    }
    
}