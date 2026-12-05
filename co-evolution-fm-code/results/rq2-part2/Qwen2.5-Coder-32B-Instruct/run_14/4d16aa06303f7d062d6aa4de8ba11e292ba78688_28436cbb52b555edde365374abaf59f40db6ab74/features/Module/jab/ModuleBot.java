package jab;

public class ModuleBot extends Module {
    // Commented out ClosestSelectEnemy and added placeholders for new ones
    // SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    // SelectEnemy selectedSelectEnemy = new LastScannedSelectEnemy(this);
    // SelectEnemy selectedSelectEnemy = new LeaderSelectEnemy(this);

    // You might want to introduce a configuration to dynamically select the strategy, for example:
    // private SelectEnemy selectedSelectEnemy;
    // public ModuleBot() {
    //     this.selectedSelectEnemy = new LastScannedSelectEnemy(this); // or any other based on your configuration
    // }

    // For the sake of example, let's use LastScannedSelectEnemy
    SelectEnemy selectedSelectEnemy = new LastScannedSelectEnemy(this);
}