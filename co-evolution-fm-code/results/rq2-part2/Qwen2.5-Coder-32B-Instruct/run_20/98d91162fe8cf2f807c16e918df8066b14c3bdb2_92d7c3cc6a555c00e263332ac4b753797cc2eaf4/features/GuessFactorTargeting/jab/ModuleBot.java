package jab;
import jab.module.Module;
import jab.targeting.GuessFactorTargeting;
public class ModuleBot extends Module {
    public ModuleBot() {
        super();
        this.gun = new GuessFactorTargeting(this);
    }
}