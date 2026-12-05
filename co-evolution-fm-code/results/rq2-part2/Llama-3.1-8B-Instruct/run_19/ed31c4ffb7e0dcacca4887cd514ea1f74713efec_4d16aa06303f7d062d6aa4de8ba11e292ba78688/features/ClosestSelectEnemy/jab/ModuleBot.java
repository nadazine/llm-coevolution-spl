package jab;

import jab.module.Module;

public class ModuleBot extends Module {
  private Radar radar;

  public ModuleBot() {
    super();
    radar = new MouseRadar(); // Update to include new radar features
  }
}