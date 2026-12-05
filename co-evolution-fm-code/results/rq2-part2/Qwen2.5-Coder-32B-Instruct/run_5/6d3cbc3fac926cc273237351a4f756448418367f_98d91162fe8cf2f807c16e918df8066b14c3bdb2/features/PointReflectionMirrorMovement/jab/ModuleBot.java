package jab;
import jab.module.BotInfo;
import jab.movement.PointReflectionMirrorMovement;
public class ModuleBot extends Module {
    Movement movement = new PointReflectionMirrorMovement(this);
}