package jab;

public class ModuleBot extends Module {
    public ModuleBot() {
        radar = new SpinningRadar(this);
        // Additional radar features can be initialized here
    }
}