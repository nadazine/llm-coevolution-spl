package jab;
import jab.module.GuessFactorGun;

public class ModuleBot extends Module {
  SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
  public Gun gun;
  public ModuleBot()
  {
    selectGun();
  }
  public void selectGun()
  {
    gun = new GuessFactorGun(this);
  }
}