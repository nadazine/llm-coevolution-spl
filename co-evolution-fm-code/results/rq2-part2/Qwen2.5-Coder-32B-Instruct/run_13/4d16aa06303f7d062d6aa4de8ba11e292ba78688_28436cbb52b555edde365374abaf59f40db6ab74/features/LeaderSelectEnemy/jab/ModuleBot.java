package jab;

import jab.selectEnemy.LeaderSelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new LeaderSelectEnemy(this);
}