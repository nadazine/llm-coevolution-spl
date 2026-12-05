package jab;
import jab.module.BotInfo;
import jab.movement.EnemyDodgingMovement;
public class ModuleBot extends Module {
    Movement movement = new EnemyDodgingMovement(this);
}