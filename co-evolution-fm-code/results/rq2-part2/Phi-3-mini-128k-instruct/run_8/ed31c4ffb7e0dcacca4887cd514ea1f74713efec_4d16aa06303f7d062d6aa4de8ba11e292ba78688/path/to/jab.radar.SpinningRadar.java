public class SpinningRadar { /* Existing functionality */}
// New private fields to hold the locked functionality states
private boolean infiniteLockEnabled;
private boolean widthLockEnabled;
private boolean turnMultiplierLockEnabled;
private boolean lazyLockEnabled;
private boolean spotlightLockEnabled;
private boolean fancyRadarEnabled;
private boolean factorLockEnabled;

// Additional getters and setters for the new locked states
public boolean isInfiniteLockEnabled() { return infiniteLockEnabled; }
public void setInfiniteLockEnabled(boolean infiniteLockEnabled) { this.infiniteLockEnabled = infiniteLockEnabled; }
public boolean isWidthLockEnabled() { return widthLockEnabled; }
public void setWidthLockEnabled(boolean widthLockEnabled) { this.widthLockEnabled = widthLockEnabled; }
public boolean isTurnMultiplierLockEnabled() { return turnMultiplierLockEnabled; }
public void setTurnMultiplierLockEnabled(boolean turnMultiplierLockEnabled) { this.turnMultiplierLockEnabled = turnMultiplierLockEnabled; }
public boolean isLazyLockEnabled() { return lazyLockEnabled; }
public void setLazyLockEnabled(boolean lazyLockEnabled) { this.lazyLockEnabled = lazyLockEnabled; }
public boolean isSpotlightLockEnabled() { return spotlightLockEnabled; }
public void setSpotlightLockEnabled(boolean spotlightLockEnabled) { this.spotlightLockEnabled = spotlightLockEnabled; }
public boolean isFancyRadarEnabled() { return fancyRadarEnabled; }
public void setFancyRadarEnabled(boolean fancyRadarEnabled) { this.fancyRadarEnabled = fancyRadarEnabled; }
public boolean isFactorLockEnabled() { return factorLockEnabled; }
public void setFactorLockEnabled(boolean factorLockEnabled) { this.factorLockEnabled = factorLockEnabled; }
} // Class end