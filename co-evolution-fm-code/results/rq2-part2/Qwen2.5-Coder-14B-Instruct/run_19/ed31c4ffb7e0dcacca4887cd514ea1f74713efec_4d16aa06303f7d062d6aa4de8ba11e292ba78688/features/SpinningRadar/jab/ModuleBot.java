package jab;

import jab.radar.SpinningRadar;

public class ModuleBot extends Module {
    Radar radar = new SpinningRadar(this);
}