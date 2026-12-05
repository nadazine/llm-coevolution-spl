package jab;

import jab.radar.SpotlightLock;

public class ModuleBot extends Module {
    Radar radar = new SpotlightLock(this);
}