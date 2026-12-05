package jab;

public class ModuleBot extends Module {
    Radar spinningRadar = new SpinningRadar(this);
    Radar theInfinityLockRadar = new TheInfinityLockRadar(this);
    Radar widthLock = new WidthLock(this);
    Radar turnMultiplierLock = new TurnMultiplierLock(this);
    Radar lazyLock = new LazyLock(this);
    Radar spotlightLock = new SpotlightLock(this);
    Radar fancyRadar = new FancyRadar(this);
    Radar factorLock = new FactorLock(this);
}