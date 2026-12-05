package jab;

import jab.radar.FancyRadar;
import jab.module.Module;

public class ModuleBot extends Module {
    public ModuleBot() { super(); }
    public ModuleBot(boolean team) { super(team); }
    public void createRadar() {
        this.radar = new FancyRadar(this);
    }
}