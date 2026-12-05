package jab;

import jab.radar.TheInfinityLockRadar;

public class ModuleBot extends Module {
    Radar radar = new TheInfinityLockRadar(this);
}