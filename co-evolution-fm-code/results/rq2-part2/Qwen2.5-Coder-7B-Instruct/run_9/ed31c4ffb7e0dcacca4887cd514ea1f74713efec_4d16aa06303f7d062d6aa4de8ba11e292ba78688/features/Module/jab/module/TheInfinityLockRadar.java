package jab.module;

public class TheInfinityLockRadar implements Radar {
    @Override
double lockDistance() {
        return Double.POSITIVE_INFINITY;
    }
}