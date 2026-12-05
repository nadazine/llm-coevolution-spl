package jab;

public class ModuleBot extends Module {
    // Removed ClosestSelectEnemy and added LastScannedSelectEnemy and LeaderSelectEnemy
    // Example: SelectEnemy selectedSelectEnemy = new LastScannedSelectEnemy(this);
    // You might want to add a config or condition to choose between these
    SelectEnemy selectedSelectEnemy;
    
    public ModuleBot() {
        // Initialize selectedSelectEnemy based on some condition or configuration
        // For simplicity, let's set it to LastScannedSelectEnemy
        selectedSelectEnemy = new LastScannedSelectEnemy(this);
    }
}