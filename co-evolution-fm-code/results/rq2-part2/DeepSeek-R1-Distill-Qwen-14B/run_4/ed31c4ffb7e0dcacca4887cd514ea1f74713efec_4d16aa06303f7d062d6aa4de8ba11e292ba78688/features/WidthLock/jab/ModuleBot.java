package jab;

import jab.radar.WidthLock;
import jab.module.Module;

public class ModuleBot extends Module {
    public ModuleBot() { super(); }
    public ModuleBot(boolean team) { super(team); }
    public void createRadar() {
        this.radar = new WidthLock(this);
    }
}