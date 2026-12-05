package jab;

public class ModuleBot extends Module {
    Gun selectedGun;

    public ModuleBot() {
        selectedGun = new CeaseFireGun(this);
    }
}