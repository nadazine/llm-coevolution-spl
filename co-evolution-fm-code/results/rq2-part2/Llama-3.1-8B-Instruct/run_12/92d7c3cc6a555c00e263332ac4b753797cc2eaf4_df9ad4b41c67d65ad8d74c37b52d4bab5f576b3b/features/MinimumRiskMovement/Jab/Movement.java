package jab.movement;

class Movement {
    private boolean useMinimumRisk = false;

    public void setFeatureOn(boolean status) {
        useMinimumRisk = status;
    }

    public boolean getFeatureStatus() {
        return useMinimumRisk;
    }
}