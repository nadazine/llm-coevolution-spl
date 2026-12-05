public class ClosestSelectEnemy extends SelectEnemy { /* Removed methods and attributes as 'ClosestSelectEnemy' feature was deprecated */ }

// ModuleBot.java - changed to use 'LastScannedSelectEnemy' instead of 'ClosestSelectEnemy'
package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new LastScannedSelectEnemy(this);
}