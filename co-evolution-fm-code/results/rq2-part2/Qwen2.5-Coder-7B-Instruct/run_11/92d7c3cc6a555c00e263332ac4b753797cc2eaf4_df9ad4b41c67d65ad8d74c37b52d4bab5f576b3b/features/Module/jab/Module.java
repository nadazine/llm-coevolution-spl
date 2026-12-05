package jab;

public class Module {
    private Targeting targeting;
    private Movement movement;

    public Module() {
        this.targeting = new AngularTargeting(this); // Default targeting strategy
        this.movement = new BasicPerpendicularMovement(this); // Default movement strategy
    }

    public void setTargeting(Targeting targeting) {
        this.targeting = targeting;
    }

    public void setMovement(Movement movement) {
        this.movement = movement;
    }
}