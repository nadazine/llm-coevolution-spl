package jab.item.gun;






public class FireWhenEnemyCloseGunModuleBot extends ModuleBot {

    private Gun fireWhenEnemyCloseGun;

    public FireWhenEnemyCloseGunModuleBot() {
        super();
        loadGun(new FireWhenEnemyCloseGun());
    }

    @Override
    protected void onBarrelSelected(String barrelName) {
        fireWhenEnemyCloseGun.fireIfConditionMet();
    }

    @Override
    public void preFire() {
        // Custom logic before firing
    }
}