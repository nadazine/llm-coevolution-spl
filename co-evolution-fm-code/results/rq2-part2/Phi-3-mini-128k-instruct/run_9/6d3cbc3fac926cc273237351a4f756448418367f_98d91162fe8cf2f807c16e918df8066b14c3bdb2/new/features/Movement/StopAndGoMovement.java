package features.Movement;
import features.Moveable;

public class StopAndGoMovement implements Movement {
    private Moveable module;

    public StopAndGoMovement(Moveable module) {
        this.module = module;
    }
    
    @Override
    public void move() {
        // Implementation for stop-and-go movement, possibly as a way to conserve energy
        // Implementation would include sudden stops and starts in the bot's movement
    }
}