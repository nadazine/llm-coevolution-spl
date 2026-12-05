package jab;

public class ModuleBot extends Module {
    jab.targeting.Targeting selectedTargeting = new jab.targeting.GuessFactorTargeting(this);
}