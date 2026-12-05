package jab;
import jab.module.BotInfo;
import jab.movement.HeadOnRammingMovement;
public class ModuleBot extends Module {
    Movement movement = new HeadOnRammingMovement(this);
}