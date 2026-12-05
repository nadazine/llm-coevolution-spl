package jab.module;
import java.util.ArrayList;
import jab.selectenemy.SelectEnemy;

public abstract class Module {
private SelectEnemy selectedSelectEnemy;

public Module() {
}
public SelectEnemy selectedSelectEnemy() {
	 if (selectedSelectEnemy == null) {
		 selectedSelectEnemy = new DefaultSelectEnemy(this);
	 }
	 return selectedSelectEnemy;
}
	public <T extends SelectEnemy> T selectedSelectEnemy(T enemy) {
		 selectedSelectEnemy = enemy;
		 return enemy;
	 }
}