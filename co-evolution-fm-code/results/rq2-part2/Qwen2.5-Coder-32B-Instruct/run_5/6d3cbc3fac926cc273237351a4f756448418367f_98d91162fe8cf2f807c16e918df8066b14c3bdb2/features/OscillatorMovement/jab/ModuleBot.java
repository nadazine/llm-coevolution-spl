package jab;
import jab.module.BotInfo;
import jab.movement.OscillatorMovement;
public class ModuleBot extends Module {
    Movement movement = new OscillatorMovement(this);
}