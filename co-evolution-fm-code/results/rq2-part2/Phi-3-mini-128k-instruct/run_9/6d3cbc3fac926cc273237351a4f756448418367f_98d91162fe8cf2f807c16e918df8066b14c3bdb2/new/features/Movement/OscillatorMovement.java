package features.Movement;
import features.Moveable;

public class OscillatorMovement implements Movement {
    private Moveable module;
    
    public OscillatorMovement(Moveable module) {
        this.module = module;
    }
    
    @Override
    public void move() {
        // Implementation for an oscillating movement strategy
        // This might mimic a sine wave-like pattern for movement
    }
}