package features.Movement;
import features.Moveable;

public class PerpendicularMirrorMovement implements Movement {
    private Moveable module;

    public PerpendicularMirrorMovement(Moveable module) {
        this.module = module;
    }
    
    @Override
    public void move() {
        // Implementation for perpendicular mirrors with movement
        // Reflects the bot's path at a 90-degree angle around a center point
    }
}