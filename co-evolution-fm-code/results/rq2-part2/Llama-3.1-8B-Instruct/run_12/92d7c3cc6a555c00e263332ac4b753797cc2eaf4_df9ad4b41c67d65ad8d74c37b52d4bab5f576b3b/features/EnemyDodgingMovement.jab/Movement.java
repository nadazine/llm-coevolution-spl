package jab.movement;

class Movement {
    private boolean useEnemyDodging = false;

    public void setFeatureOn(boolean status) {
        useEnemyDodging = status;
    }

    public boolean getFeatureStatus() {
        return useEnemyDodging;
    }
}