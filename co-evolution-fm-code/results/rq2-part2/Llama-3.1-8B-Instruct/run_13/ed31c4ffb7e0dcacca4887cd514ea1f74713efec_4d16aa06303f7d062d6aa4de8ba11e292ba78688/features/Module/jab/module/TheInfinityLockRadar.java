package jab.module;

import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;

public class TheInfinityLockRadar extends Radar {
    public void paint(final Graphics2D g, final int x, final int y) {
        // Infinite loop suppression using infinity locking
        g.fill(new Ellipse2D.Double(x, y, 50, 50));
    }
}