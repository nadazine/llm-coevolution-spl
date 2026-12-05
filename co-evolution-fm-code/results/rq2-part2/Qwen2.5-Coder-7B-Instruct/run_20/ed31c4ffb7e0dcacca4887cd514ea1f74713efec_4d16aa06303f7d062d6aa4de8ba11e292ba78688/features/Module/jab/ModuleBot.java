package jab;

public class ModuleBot extends Module {
    Radar radar;

    public ModuleBot() {
        radar = new SpinningRadar();
    }

    public void updateRadar() {
        radar.updateRadar();
    }
}