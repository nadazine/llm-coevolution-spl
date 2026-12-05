package jab.targeting;

import jab.module.ObjectInfo;
import jab.module.Radars;

public class BulletShielding extends Radars {

    public BulletShielding(ObjectInfo ownInfo) {
        super(ownInfo);
    }

    // Implement Bullet Shielding algorithm here
    public void shield(objectInfo targetInfo) {
        // Example: Simple logic to shield
        if (targetInfo.distance < this.ownInfo.distance * 2) {
            // Shield
        }
    }
}