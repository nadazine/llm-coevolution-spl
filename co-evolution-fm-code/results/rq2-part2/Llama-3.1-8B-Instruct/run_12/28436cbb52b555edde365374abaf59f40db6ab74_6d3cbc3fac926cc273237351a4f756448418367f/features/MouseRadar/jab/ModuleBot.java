package jab;
import jab.module.BotInfo;

public class ModuleBot extends Module {

    SelectEnemy mouseTargetingSelectEnemy = new SelectEnemy();

    public void setMouseTargetingMouseTargeting(SelectEnemy mouseTargeting) {
        mouseTargetingSelectEnemy = mouseTargeting;
    }

    public SelectEnemy getMouseTargetingMouseTargeting() {
        return mouseTargetingSelectEnemy;
    }

}