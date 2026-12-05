package jab.movement;

import jab.module.Module;

public class EnemyDodgingMovement implements Movement {
    Module bot;

    public EnemyDodgingMovement(Module bot) {
        this.bot = bot;
    }

    public void move() {
        // Implementation for EnemyDodgingMovement
        // Example: Simple evasion logic
        double enemyAngle = bot.enemyAngle;
        bot.setDirection(enemyAngle + 90);
    }
}