package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new LeaderSelectEnemy(this); // Assuming 'LeaderSelectEnemy' is the new default
}