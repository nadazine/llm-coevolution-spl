package jab;

public class ModuleBot extends Module {
    Movement movement;
    public ModuleBot() {
        movement = new KeyboardMovement(this);
    }

    public void update() {
        updateRadar(Radar.DETAILED);
        updateRadar(Radar.SPOTLIGHT);
        // Additional radar updates if needed
        movement.move();
    }
}