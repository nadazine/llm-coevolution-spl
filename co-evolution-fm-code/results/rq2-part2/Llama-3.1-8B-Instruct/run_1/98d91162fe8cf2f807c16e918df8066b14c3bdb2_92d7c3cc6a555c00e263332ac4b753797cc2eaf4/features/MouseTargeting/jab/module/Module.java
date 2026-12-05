package jab.module;
class Module {
  SelectEnemy selectedSelectEnemy;
  Gun gun;
  //Change selected gun to GuessFactorGun
  public Module()
  {
    selectGun();
  }
  //Change gun initialization function
  public void gunInitialization()
  {
    //logic for guess factor gun initialization
  }
  public void selectGun()
  {
    gun = new GuessFactorGun(this);
  }
}