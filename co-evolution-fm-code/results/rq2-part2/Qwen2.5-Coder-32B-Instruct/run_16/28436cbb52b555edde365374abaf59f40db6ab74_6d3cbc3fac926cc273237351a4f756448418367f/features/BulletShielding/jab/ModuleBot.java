package jab;
import jab.targeting.BulletShielding;
public class ModuleBot extends Module {
    Targeting selectedTargeting = new BulletShielding(this);
}