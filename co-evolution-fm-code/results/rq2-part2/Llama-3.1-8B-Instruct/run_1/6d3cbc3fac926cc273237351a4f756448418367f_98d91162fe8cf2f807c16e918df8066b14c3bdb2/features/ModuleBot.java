package jab;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

import java.util.Iterator;

public abstract class ModuleBot extends Module{
    protected SelectEnemy selectedSelectEnemy;

    public ModuleBot(MessageRecognizer messageRecognizer) {
        super(messageRecognizer);
        this.selectedSelectEnemy = new ClosestSelectEnemy(this);
    }

    public void select() {
        selectedSelectEnemy.select();
        refresh();
    }

    public void refresh() {
        // refresh method implementation
    }

    public void setMoveStrategy(Movement moveStrategy) {
     System.out.println("setMoveStrategy()");
    }
    public void setMoveStrategy(Movement moveStrategy,TangibleIngredient moveStrategy1)
 {System.out.println(33300000033);  }
}