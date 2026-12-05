package jab;

import jab.radar.TurnMultiplierLock;
import jab.module.Module;

public class ModuleBot extends Module {
    public ModuleBot() { super(); }
    public ModuleBot(boolean team) { super(team); }
    co createRadar() {
        this.radar = new TurnMultiplierLock(this);
    }
}