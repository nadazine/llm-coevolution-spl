package jab;

import java.util.Iterator;
import jab.module.BotInfo;
import jab.module.Module;
import jab.selectEnemy.ClosestSelectEnemy;

public class ModuleBot extends Module {
    ClosestSelectEnemy selectedClosestSelectEnemy = new ClosestSelectEnemy(this);
    // Other code elements are omitted for brevity
}