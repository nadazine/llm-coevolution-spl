package jab;
import jab.module.BotInfo;
import jab.movement.VerticalMirrorMovement;
public class ModuleBot extends Module {
    Movement movement = new VerticalMirrorMovement(this);
}