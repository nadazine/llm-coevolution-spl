package jab.radar;

public class SpinningRadar extends Radar {
    @Override
    public void paint(final Graphics2D g, final int x, final int y) {
        // Simple spinning radar implementation
        g.fill(new Ellipse2D.Double(x, y, 50, 50));
    }

    @Override
    public void zoom(int zoomFactor) {
        super.zoom(zoomFactor);
    }
}