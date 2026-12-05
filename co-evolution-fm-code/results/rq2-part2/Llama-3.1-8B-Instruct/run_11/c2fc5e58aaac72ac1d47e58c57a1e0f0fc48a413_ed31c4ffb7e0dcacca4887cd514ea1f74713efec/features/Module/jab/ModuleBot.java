package jab;

public class ModuleBot extends Module {
    private Radar radar;
    private SelectEnemy selectedSelectEnemy;
    private Movement movement;
    private SelectEnemy strongestSelectEnemy = new StrongestSelectEnemy(this);

    public ModuleBot(Moduel movement = new NoMovement(this);
      selectedSelectEnemy = new ClosestSelectEnemy(this);
      strongestSelectEnemy = new StrongestSelectEnemy(this);
    }