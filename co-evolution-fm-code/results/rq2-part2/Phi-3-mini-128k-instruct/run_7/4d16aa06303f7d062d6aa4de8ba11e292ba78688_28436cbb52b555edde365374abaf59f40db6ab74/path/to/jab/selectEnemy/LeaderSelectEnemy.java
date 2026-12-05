public class LeaderSelectEnemy extends SelectEnemy { /* Class content */ }

// ModuleBot.java - rewritten to use 'LeaderSelectEnemy' instead of 'ClosestSelectEnemy'
package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new LeaderSelectEnemy(this);
}