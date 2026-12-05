public class BotInfo {
    public BotInfo(double distance, boolean teammate) {
        this.distance = distance;
        this.teammate = teammate;
    }
    private double distance;
    private boolean teammate;
    public double getDistance() { return distance; }
    public boolean isTeammate() { return teammate; }
    public void setDistance(double distance) { this.distance = distance; }
    public void setTeammate(boolean teammate) { this.teammate = teammate; }
}