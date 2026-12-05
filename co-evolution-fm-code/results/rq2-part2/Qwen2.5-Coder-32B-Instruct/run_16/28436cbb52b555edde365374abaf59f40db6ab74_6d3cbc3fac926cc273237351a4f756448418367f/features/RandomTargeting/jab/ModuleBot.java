package jab;
import jab.targeting.RandomTargeting;
public class ModuleBot extends Module {
    Targeting selectedTargeting = new RandomTargeting(this);
}