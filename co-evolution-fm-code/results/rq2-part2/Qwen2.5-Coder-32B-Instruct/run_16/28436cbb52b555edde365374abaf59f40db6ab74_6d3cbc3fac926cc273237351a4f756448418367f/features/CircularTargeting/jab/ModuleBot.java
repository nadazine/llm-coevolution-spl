package jab;
import jab.targeting.CircularTargeting;
public class ModuleBot extends Module {
    Targeting selectedTargeting = new CircularTargeting(this);
}