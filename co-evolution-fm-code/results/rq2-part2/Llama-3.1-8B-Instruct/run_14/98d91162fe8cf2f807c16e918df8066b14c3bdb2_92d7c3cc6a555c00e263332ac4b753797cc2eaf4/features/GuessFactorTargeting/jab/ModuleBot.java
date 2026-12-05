package jab;

import jab.module.Module;
import jab.module.GuessFactorTargeting;

public class ModuleBot extends Module { 
 public SelectEnemy selectedSelectEnemy = new GuessFactorTargeting(this);