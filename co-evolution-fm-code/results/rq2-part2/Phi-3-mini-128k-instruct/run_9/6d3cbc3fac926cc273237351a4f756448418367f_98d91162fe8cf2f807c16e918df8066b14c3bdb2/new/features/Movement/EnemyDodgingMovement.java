package features.Movement;
import features.Moveable;

public class EnemyDodgingMovement implements Movement {
    private Moveable module;

    public EnemyDodgingMovement(Moveable module) {
        this.module = module;
    }
    
    @Override
    public void move() {
        // Implementation for dodging around enemies
        // Logic for avoiding enemy fire and maneuvering quickly around them
    }
}