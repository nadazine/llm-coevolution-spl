package jab;

import jab.module.Module;

import java.util.ArrayList;
import java.util.List;

public class ModuleBot extends Module {
    private List<Radar> radars = new ArrayList<>();

    public ModuleBot() {
        radars.add(new Radar() {
            @Override
            public double lockDistance() {
                return 100.0; // Default radar distance
            }
        });
        radars.add(new TheInfinityLockRadar());
        radars.add(new WidthLock());
        radars.add(new TurnMultiplierLock());
        radars.add(new LazyLock());
        radars.add(new SpotlightLock());
        radars.add(new FancyRadar());
        radars.add(new FactorLock());
    }
}