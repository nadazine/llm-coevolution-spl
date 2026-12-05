package jab;

import jab.radar.TurnMultiplierLock;

public class ModuleBot extends Module {
    Radar radar = new TurnMultiplierLock(this);
}