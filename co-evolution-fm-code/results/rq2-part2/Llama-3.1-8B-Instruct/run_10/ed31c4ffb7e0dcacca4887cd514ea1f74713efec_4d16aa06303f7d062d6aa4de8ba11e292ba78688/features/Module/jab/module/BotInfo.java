package jab.module;

import java.util.Option;

class BotInfo {
	private int PID;
	private double distance;
	public BotInfo(int PID, double distance) {
		this.PID = PID;
		this.distance = distance;
	}
	public int getPID() {
		return PID;
	}
	public double getDistance() {
		return distance;
	}
	public boolean isTeammate() {
		return false;
	}
}