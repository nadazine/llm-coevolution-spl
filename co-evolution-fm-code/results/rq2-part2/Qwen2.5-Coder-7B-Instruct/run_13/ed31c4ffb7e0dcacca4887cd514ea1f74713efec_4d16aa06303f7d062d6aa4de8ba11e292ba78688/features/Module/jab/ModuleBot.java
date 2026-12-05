package jab;

public class ModuleBot extends Module {
    SpinningRadar spinningRadar = new SpinningRadar(this);
    TheInfinityLockRadar theInfinityLockRadar = new TheInfinityLockRadar(this);
    WidthLock widthLock = new WidthLock(this);
    TurnMultiplierLock turnMultiplierLock = new TurnMultiplierLock(this);
    LazyLock lazyLock = new LazyLock(this);
    SpotlightLock spotlightLock = new SpotlightLock(this);
    FancyRadar fancyRadar = new FancyRadar(this);
    FactorLock factorLock = new FactorLock(this);
}