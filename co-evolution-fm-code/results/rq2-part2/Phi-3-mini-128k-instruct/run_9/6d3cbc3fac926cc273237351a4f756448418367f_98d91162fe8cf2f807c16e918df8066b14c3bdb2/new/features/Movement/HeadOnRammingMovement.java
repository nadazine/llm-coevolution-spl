package features.Movement;
import features.Moveable;

public class HeadOnRammingMovement implements Movement {
    private Moveable module;

    public HeadOnRammingMovement(Moveable module) {
        this.module = module;
    }
    
    @Override
    public void move() {
        // Implementation for ramming into the target head-on
        // Logic specific to head-on approach, likely aggressive or direct
    }
}