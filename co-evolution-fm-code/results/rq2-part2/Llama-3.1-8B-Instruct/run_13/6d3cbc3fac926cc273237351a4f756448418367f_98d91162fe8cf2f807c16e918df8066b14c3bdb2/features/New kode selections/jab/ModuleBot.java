package jab;

import java.util.Iterator;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;

public class ModuleBot extends Module {

    SelectEnemy selectedSelectEnemy = new BaseSelectEnemy(this);
    //For each new selectStrategy handle this section
}