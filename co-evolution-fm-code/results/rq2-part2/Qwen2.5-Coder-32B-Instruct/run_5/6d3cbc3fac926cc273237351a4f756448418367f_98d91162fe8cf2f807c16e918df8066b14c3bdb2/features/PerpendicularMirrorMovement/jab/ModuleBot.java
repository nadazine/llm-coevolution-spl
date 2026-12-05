package jab;
import jab.module.BotInfo;
import jab.movement.PerpendicularMirrorMovement;
public class ModuleBot extends Module {
    Movement movement = new PerpendicularMirrorMovement(this);
}