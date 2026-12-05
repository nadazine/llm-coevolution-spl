package jab;

public class ModuleBot extends Module {

    Radar radar;

    public ModuleBot() {
        // Initialize radar based on selected feature
    }

    public void setRadar(Radar radar) {
        this.radar = radar;
    }

    public void updateRadar() {
        radar.track();
    }
}