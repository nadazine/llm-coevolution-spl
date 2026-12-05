package features.Movement;
import features.Moveable;

public class RaikoMovement implements Movement {
    private Moveable module;

    public RaikoMovement(Moveable module) {
        this.module = module;
    }
    
    @Override
    public void move() {
        // Implementation for Raiko's dance or specific patterned movement
        // This might involve a pre-set pattern or dance-like moves
    }
}