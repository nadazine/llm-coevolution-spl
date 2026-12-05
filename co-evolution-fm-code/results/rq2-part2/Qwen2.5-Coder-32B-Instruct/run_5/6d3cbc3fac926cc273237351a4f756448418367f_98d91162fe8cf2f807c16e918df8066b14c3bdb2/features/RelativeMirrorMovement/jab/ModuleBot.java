package jab;
import jab.module.BotInfo;
import jab.movement.RelativeMirrorMovement;
public class ModuleBot extends Module {
    Movement movement = new RelativeMirrorMovement(this);
}