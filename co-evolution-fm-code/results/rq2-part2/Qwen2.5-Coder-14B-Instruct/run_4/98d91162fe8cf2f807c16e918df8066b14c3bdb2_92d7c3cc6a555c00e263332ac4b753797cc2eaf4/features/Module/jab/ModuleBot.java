package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Targeting targeting = new NoTargeting(this);
    Gun gun = new CeaseFireGun(this);

    public ModuleBot() {
        if (hasFeature('GuessFactorTargeting')) {
            targeting = new GuessFactorTargeting(this);
        }
        if (hasFeature('FireWhenEnemyCloseGun')) {
            gun = new FireWhenEnemyCloseGun(this);
        }
        // Add similar checks for other new features
    }
}