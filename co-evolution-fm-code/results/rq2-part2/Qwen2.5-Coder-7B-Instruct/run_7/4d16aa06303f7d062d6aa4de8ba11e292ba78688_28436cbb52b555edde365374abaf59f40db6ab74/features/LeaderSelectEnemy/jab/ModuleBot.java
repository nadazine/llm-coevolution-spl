package jab;

public class ModuleBot extends Module {
    LastScannedSelectEnemy lastScannedSelectEnemy = new LastScannedSelectEnemy(this);
    LeaderSelectEnemy leaderSelectEnemy = new LeaderSelectEnemy(this);
}