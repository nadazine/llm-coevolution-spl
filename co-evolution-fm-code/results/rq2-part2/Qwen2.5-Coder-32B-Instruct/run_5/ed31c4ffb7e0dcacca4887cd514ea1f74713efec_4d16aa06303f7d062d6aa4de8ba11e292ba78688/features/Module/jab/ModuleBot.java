package jab;
import jab.module.Radar;

public class ModuleBot extends Module {
    public ModuleBot() {
        // Initialize the Radar as an example with SpinningRadar
        this.radar = new SpinningRadar(this);
    }

    public Radar radar;

    // Method to set Radar dynamically
    public void setRadar(Radar radar) {
        this.radar = radar;
    }

    @Override
    public void execute() {
        // Call the performRadar method of the active Radar
        if (radar != null) {
            radar.performRadar();
        }
        // Other functionalities...
    }
}