package jab.module; import jab.module.SelectEnemy; import jab.selectEnemy.SelectEnemy;
 public class Module {
    public SelectEnemy selectedSelectEnemy;

    public Module() {
        selectedSelectEnemy = new RandomTargeting(this);
    }
}