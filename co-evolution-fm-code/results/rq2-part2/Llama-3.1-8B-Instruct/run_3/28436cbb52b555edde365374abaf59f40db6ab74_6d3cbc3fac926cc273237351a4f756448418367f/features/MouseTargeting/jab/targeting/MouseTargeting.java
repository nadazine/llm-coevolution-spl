package jab.targeting;

/**
 * This class represents the Mouse Targeting feature
 */
public class MouseTargeting {

    private Targeting targeting;

    public MouseTargeting(Targeting targeting) {
        this.targeting = targeting;

    }

    public void target() {
        double angle = MouseInfo.getPointerInfo().getLocation().getY() - Robot.getGraphics().getY();
        Robot.getAnimator().setTurnGunRight(gun TURN_RATE*(angle - robot.getGunAngle()));
    }
}