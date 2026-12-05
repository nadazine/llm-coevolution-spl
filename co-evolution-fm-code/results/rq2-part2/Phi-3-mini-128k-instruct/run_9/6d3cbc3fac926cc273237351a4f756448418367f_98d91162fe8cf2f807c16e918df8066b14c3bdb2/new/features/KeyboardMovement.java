package features.Movement;
import features.Moveable;

public class KeyboardMovement implements Movement {
    private Moveable module;

    public KeyboardMovement(Moveable module) {
        this.module = module;
    }
    
    @Override
    public void move() {
        // Implementation for bot movement based on keyboard input
        // Might allow for direct control or fine-tuning from keypresses
    }
}