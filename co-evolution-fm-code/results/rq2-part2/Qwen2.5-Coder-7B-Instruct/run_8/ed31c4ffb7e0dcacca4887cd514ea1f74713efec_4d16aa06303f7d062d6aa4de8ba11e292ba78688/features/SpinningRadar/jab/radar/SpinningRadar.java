package jab.radar;

public class SpinningRadar extends Radar {
    private TheInfinityLockRadar theInfinityLockRadar = new TheInfinityLockRadar();

    @Override
    public void lock() {
        theInfinityLockRadar.lockBot(bot);
    }
}