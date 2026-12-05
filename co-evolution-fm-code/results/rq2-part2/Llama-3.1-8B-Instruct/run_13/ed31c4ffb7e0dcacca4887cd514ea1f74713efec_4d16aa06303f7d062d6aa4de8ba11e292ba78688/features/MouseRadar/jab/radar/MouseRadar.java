package jab.radar;

import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;

public class MouseRadar extends Radar {
    public void paint(final Graphics2D g, final int x, final int y) {
        // Simple mouse-based radar implementation
        g.fill(new Ellipse2D.Double(x, y, 60, 60));
    }

    @Override
    public void zoom(int zoomFactor) {
        super.zoom(zoomFactor);
    }
}