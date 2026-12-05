package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);

   Movement selectedMovement = new NoMovement(this);

    Targeting selectedTargeting = new CustomTargeting(this);
}