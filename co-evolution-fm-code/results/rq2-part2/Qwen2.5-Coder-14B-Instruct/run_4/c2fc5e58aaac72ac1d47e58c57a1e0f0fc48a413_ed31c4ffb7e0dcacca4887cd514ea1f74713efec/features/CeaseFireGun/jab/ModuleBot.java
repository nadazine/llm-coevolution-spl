package features.CeaseFireGun.jab;

import features.Module.jab.ModuleBot;
import features.Module.jab.module.Gun;

public class ModuleBot extends Module {
    public Gun gun = new CeaseFireGun(this);
}