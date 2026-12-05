package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Targeting selectedTargeting = new HeadOnTargeting(this);
    // Other modifications as per the new feature set
}