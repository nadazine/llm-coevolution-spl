package jab;

public class ModuleBot extends Module {
    private Movement movement = new KeyboardMovement(this);
    private SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    private SelectEnemy weakestSelectEnemy = new WeakestSelectEnemy(this);
}