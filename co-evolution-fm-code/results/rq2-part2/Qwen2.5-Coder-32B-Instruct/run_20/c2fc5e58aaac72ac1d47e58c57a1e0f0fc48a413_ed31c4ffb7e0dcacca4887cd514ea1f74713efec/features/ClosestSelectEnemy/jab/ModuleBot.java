package jab;
import jab.selectEnemy.ClosestSelectEnemy;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
}