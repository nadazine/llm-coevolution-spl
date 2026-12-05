package jab;

import jab.radar.WidthLock;

public class ModuleBot extends Module {
    Radar radar = new WidthLock(this);
}