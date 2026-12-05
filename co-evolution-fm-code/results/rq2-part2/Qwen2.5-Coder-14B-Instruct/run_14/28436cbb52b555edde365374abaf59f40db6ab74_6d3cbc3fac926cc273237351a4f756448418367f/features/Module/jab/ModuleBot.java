package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Targeting selectedTargeting = new HeadOnTargeting(this);
}