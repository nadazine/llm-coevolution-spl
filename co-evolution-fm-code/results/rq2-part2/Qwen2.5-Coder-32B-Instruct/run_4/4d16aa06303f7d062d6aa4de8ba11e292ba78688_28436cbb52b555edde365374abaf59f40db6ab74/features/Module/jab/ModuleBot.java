package jab;

public class ModuleBot extends Module {
    // Assuming the default selection strategy is LeaderSelectEnemy
    SelectEnemy selectedSelectEnemy = new LeaderSelectEnemy(this);
}