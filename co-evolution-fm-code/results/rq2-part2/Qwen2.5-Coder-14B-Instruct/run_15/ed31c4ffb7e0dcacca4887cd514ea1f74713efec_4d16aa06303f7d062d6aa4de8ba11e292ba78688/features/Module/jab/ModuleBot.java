package jab;

public class ModuleBot extends Module {
    Radar radar;

    public ModuleBot() {
        super();
    }

    public void setRadar(Radar radar) {
        this.radar = radar;
    }

    public void executeRadar() {
        if (radar != null) {
            radar.detect();
        }
    }
}