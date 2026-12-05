package jab;
import jab.targeting.AreaTargeting;
public class ModuleBot extends Module {
    Targeting selectedTargeting = new AreaTargeting(this);
}