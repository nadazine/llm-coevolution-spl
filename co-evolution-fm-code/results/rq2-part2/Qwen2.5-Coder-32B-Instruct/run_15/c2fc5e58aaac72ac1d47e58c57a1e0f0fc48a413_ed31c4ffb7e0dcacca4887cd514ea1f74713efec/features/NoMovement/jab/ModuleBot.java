package jab;

public class ModuleBot extends Module {

    public ModuleBot() {
        this.movement = new NoMovement(this);
    }

}