package features.Movement;
import features.Moveable;

public class HorizontalMirrorMovement implements Movement {
    private Moveable module;

    public HorizontalMirrorMovement(Moveable module) {
        this.module = module;
    }
    
    @Override
    public void move() {
        // Implementation for horizontal mirroring of the bot's movement
        // Could involve reflecting the bot'n's current trajectory across a horizontal axis
    }
}