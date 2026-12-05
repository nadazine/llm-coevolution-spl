package jab.movement;

class Movement {
    private boolean useRaikoMovement = false;

    public void setFeatureOn(boolean status) {
        useRaikoMovement = status;
    }

    public boolean getFeatureStatus() {
        return useRaikoMovement;
    }
}