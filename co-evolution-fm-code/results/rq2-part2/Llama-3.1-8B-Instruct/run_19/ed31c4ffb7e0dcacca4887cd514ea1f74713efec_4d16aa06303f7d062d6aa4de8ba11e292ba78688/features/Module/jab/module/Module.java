package jab.module;
import jab.module.Radar; // Update to include new radar features

public class Module {
  // ... existing code ...
  private Radar radar;

  public void enableRadar() {
    radar = new MouseRadar(); // Update to include new radar features
  }
}