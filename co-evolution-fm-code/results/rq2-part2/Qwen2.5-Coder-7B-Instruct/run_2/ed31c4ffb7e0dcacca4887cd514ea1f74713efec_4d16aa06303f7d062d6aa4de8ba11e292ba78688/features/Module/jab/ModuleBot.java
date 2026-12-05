package jab;

import jab.module.Module;
import jab.radar.SpinningRadar;
import jab.radar.TheInfinityLockRadar;
import jab.radar.WidthLock;
import jab.radar.TurnMultiplierLock;
import jab.radar.LazyLock;
import jab.radar.SpotlightLock;
import jab.radar.FancyRadar;
import jab.radar.FactorLock;

public class ModuleBot extends Module {
    SpinningRadar spinningRadar = new SpinningRadar("SpinningRadar", "SpinningRadar id", "SpinningRadar description");
    TheInfinityLockRadar theInfinityLockRadar = new TheInfinityLockRadar("TheInfinityLockRadar", "TheInfinityLockRadar id", "TheInfinityLockRadar description");
    WidthLock widthLock = new WidthLock("WidthLock", "WidthLock id", "WidthLock description");
    TurnMultiplierLock turnMultiplierLock = new TurnMultiplierLock("TurnMultiplierLock", "TurnMultiplierLock id", "TurnMultiplierLock description");
    LazyLock lazyLock = new LazyLock("LazyLock", "LazyLock id", "LazyLock description");
    SpotlightLock spotlightLock = new SpotlightLock("SpotlightLock", "SpotlightLock id", "SpotlightLock description");
    FancyRadar fancyRadar = new FancyRadar("FancyRadar", "FancyRadar id", "FancyRadar description");
    FactorLock factorLock = new FactorLock("FactorLock", "FactorLock id", "FactorLock description");
}