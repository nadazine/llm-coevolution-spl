package jab;
import jab.targeting.NoTargeting;
public class ModuleBot extends Module {
    Targeting selectedTargeting = new NoTargeting(this);
}