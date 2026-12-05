package jab.item.gun;

public class MouseClickGunModuleBot extends ModuleBot {

    private MouseClickGun mouseClickGun;

    public MouseClickGunModuleBot() {
        super();
        loadGun(new MouseClickGun());
    }

    @Override
    protected void onBarrelSelected(String barrelName) {
        mouseClickGun.onBarrelSelected();
    }
}