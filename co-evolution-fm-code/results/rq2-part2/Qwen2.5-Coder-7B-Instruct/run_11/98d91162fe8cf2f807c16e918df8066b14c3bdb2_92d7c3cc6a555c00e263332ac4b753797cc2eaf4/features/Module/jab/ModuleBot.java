package jab;

public class ModuleBot extends Module {
    AreaTargeting areaTargeting = new AreaTargeting(this);
    GuessFactorTargeting guessFactorTargeting = new GuessFactorTargeting(this);
}