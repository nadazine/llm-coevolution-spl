package jab;

public class ModuleBot extends Module {
    SayModule sayModule = new SayModule(this);
    Radar sayRadar = new Radar(this);
    Movement movement = new Movement(this);
    Function function = new Function(this);
    SelectEnemy strongSelectEnemy = new StrongestSelectEnemy(this);
    SelectEnemy weakestSelectEnemy = new WeakestSelectEnemy(this);
    AreaTargeting areaTargeting = new AreaTargeting(this);
    GuessFactorTargeting guessFactorTargeting = new GuessFactorTargeting(this);
    MouseTargeting mouseTargeting = new MouseTargeting(this);
    MaximumPowerGun maximumPowerGun = new MaximumPowerGun(this);
    FireWhenEnemyCloseGun fireWhenEnemyCloseGun = new FireWhenEnemyCloseGun(this);
    DistancePowerGun distancePowerGun = new DistancePowerGun(this);
    PowerAccordingToEnergyGun powerAccordingToEnergyGun = new PowerAccordingToEnergyGun(this);
    PowerAccordingToEnemyEnergyGun powerAccordingToEnemyEnergyGun = new PowerAccordingToEnemyEnergyGun(this);
    CeaseFireGun ceaseFireGun = new CeaseFireGun(this);
    ChaseBullet chaseBullet = new ChaseBullet(this);
    MinimumPowerGun minimumPowerGun = new MinimumPowerGun(this);
    MouseClickGun mouseClickGun = new MouseClickGun(this);
}