package jab;

import jab.radar.FactorLock;

public class ModuleBot extends Module {
    Radar radar = new FactorLock(this);
}