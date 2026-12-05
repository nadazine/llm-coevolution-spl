package features.Movement;
import features.Moveable;

public class DistancingMovement implements Movement {
    private Moveable module;
    
    public DistancingMovement(Moveable module) {
        this.module = module;
    }
    
    @Override
    public void move() {
        // Implementation for maintaining a safe distance from enemies
        // Could include adaptive or reactionary tactics
    }
}