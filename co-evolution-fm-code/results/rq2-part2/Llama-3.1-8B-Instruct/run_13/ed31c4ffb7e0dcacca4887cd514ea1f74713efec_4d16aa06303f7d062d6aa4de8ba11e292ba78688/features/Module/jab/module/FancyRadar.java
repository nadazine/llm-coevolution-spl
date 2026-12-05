package jab.module;

import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;

public class FancyRadar extends Radar {
    public void paint(final Graphics2D g, final int x, final int y) {
        // Advanced radar visualization using fancy radar
        g.fill(new Ellipse2D.Double(x, y, 70, 70));
    }
}