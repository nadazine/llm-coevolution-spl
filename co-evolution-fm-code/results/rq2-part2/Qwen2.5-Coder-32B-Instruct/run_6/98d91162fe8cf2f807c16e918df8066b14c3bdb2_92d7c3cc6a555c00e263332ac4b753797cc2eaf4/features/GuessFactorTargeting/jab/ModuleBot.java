package jab;

public class ModuleBot extends Module {
    jab.module.Targeting selectedTargeting = new jab.targeting.GuessFactorTargeting(this);
}