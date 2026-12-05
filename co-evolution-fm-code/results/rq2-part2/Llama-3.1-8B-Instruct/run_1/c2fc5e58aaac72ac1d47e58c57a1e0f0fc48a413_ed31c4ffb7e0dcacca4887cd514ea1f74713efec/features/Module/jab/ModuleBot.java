package jab;

class ModuleBot extends Module {

    SelectEnemy selectEnemy; // Use polymorphism to select the selectEnemy
    Gun gun; // Use polymorphism to select the gun

    public ModuleBot() {
        selectEnemy = getSelectEnemy();
        gun = getGun();
    }

    private SelectEnemy getSelectEnemy() {
        // Dynamically select the selectEnemy
    }

    private Gun getGun() {
        // Dynamically select the gun
    }
}