package jab;
import jab.movement.NoMovement;
import jab.gun.CeaseFireGun;
public class ModuleBot extends Module {
    protected Movement selectedMovement = new NoMovement(this);
    protected Gun selectedGun = new CeaseFireGun(this);
    protected SelectEnemy selectedSelectEnemy;
    public ModuleBot() {
        selectedSelectEnemy = new jab.selectEnemy.ClosestSelectEnemy(this);
    }
}