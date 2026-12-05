package jab.gun;

import jab.module.Module;
import jab.module.Gun;

public class DistancePowerGun extends Gun {
 public DistancePowerGun(Module bot) {
 super(bot);
 }

 public int getPower() {
 // Implementation based on distance
 return 1; // Placeholder return value
 }
}