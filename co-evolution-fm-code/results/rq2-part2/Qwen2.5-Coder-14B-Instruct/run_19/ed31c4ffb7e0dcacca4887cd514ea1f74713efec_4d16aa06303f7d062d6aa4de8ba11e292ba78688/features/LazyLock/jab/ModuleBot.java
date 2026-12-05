package jab;

import jab.radar.LazyLock;

public class ModuleBot extends Module {
    Radar radar = new LazyLock(this);
}