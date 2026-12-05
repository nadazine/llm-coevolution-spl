package jab;
import jab.movement.StopAndGoMovement;
public class ModuleBot extends Module {
    StopAndGoMovement movement = new StopAndGoMovement(this);
}