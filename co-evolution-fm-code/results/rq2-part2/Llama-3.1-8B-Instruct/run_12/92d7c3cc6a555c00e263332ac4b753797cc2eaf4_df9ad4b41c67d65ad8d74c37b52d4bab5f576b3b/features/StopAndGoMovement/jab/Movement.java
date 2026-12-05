package jab.movement;

class Movement {
    private boolean useStopAndGo = false;

    public void setFeatureOn(boolean status) {
        useStopAndGo = status;
    }

    public boolean getFeatureStatus() {
        return useStopAndGo;
    }
}