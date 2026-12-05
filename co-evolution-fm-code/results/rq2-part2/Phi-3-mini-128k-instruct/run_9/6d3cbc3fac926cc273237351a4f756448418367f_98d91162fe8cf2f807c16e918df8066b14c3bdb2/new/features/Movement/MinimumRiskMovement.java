package features.Movement;
import features.Moveable;

public class MinimumRiskMovement implements Movement {
    private Moveable module;

    public MinimumRiskMovement(Moveable module) {
        this.module = module;
    }
    
    @Override
    public void move() {
        // Implementation for movement avoiding the highest risks
        // Strategy to minimize exposure to danger, such as enemy fire
    }
}