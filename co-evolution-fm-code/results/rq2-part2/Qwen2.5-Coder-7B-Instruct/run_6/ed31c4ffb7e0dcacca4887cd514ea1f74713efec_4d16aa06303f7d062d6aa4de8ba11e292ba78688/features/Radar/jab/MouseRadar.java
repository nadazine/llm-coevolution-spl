package features.Radar.jab;

import features.newRadarFeatures.MouseRadar;

public class MouseRadar extends BaseRadar {
    public void lock() {
        super.lock();
        MouseRadar.mouseRadarLock();
    }

    private static void mouseRadarLock() {
        // Implementation for MouseRadar locking
    }
}