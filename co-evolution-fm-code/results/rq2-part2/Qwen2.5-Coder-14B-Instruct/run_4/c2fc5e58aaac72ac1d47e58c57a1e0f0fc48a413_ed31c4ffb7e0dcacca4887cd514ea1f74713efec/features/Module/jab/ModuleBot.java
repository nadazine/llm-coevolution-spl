package features.Module.jab;

import features.Module.jab.module.Movement;
import features.Module.jab.module.SelectEnemy;
import features.Module.jab.module.Targeting;
import features.Module.jab.module.Radar;
import features.Module.jab.module.Gun;
import features.Module.jab.module.Module;

public class ModuleBot extends Module {
    public Movement movement;
    public SelectEnemy selectEnemy;
    public Targeting targeting;
    public Radar radar;
    public Gun gun;
}