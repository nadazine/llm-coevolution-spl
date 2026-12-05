package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public ModuleBot() {
        // Constructor without specifying the select enemy type to be chosen at runtime
    }

    public void setSelectEnemy(SelectEnemy selectEnemy) {
        this.selectedSelectEnemy = selectEnemy;
    }

    public void selectEnemy() {
        if (selectedSelectEnemy != null) {
            selectedSelectEnemy.select();
        }
    }

    // Other methods and properties...
}