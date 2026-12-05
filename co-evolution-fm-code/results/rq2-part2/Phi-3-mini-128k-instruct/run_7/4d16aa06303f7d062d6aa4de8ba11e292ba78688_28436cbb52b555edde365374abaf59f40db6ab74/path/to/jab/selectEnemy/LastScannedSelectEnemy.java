public class LastScannedSelectEnemy extends SelectEnemy { /* Class content */ }

// ModuleBot.java - rewritten to use 'LastScannedSelectEnemy' instead of 'ClosestSelectEnemy'
package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new LastScannedSelectEnemy(this);
}