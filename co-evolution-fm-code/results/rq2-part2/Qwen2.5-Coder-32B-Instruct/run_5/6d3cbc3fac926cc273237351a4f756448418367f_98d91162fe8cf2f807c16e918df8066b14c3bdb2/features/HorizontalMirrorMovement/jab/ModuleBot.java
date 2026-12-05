package jab;
import jab.module.BotInfo;
import jab.movement.HorizontalMirrorMovement;
public class ModuleBot extends Module {
    Movement movement = new HorizontalMirrorMovement(this);
}