package jab;

import jab.module.Radar;

public class ModuleBot extends Module {
    Radar selectedRadar = new SpinningRadar(this);
}