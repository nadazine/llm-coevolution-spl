package jab;

public class ModuleBot extends Module {

    private Gun gun = new MouseClickGun(this);

    public ModuleBot() {
        this.gun = gun;
    }
}