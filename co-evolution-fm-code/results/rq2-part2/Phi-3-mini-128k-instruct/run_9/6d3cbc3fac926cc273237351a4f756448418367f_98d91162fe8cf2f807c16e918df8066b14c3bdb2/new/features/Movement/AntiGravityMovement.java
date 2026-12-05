package features.Movement;
import features.Moveable;

public class AntiGravityMovement implements Movement {
    private Moveable module;

    public AntiGravityMovement(Moveable module) {
        this.module = module;
    }
    
    @Override
    public void move() {
        // Implementation for anti-gravity movement
        // This could simulate a bouncing-like or floating effect
    }
}