package jab.module;

import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;

public class SpotlightLock extends Radar {
    public void paint(final Graphics2D g, final int x, final int y) {
        // Spotlighting specific areas using spotlight lock
        g.fill(new Ellipse2D.Double(x, y, 20, 20));
    }
}