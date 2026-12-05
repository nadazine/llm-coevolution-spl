package features.Radar;

import java.util.Iterator;
import features.module.BotInfo;
import features.module.Module;
import features.module.SelectEnemy;
import features.Radar.features.SpinningRadar.SpinningRadar;
import features.Radar.features.TheInfinityLockRadar.TheInfinityLockRadar;
import features.Radar.features.WidthLock.WidthLock;
import features.Radar.features.TurnMultiplierLock.TurnMultiplierLock;
import features.Radar.features.LazyLock.LazyLock;
import features.Radar.features.SpotlightLock.SpotlightLock;
import features.Radar.features.FancyRadar.FancyRadar;
import features.Radar.features.FactorLock.FactorLock;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    Radar selectedRadar = new SpinningRadar();

    public void setRadar(Radar radar) {
        this.selectedRadar = radar;
    }

    public void lockTarget() {
        selectedRadar.lockTarget();
    }
}