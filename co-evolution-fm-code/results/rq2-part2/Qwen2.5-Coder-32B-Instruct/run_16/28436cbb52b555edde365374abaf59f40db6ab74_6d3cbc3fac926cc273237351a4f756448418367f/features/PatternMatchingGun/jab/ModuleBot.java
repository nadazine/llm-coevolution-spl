package jab;
import jab.targeting.PatternMatchingGun;
public class ModuleBot extends Module {
    Targeting selectedTargeting = new PatternMatchingGun(this);
}