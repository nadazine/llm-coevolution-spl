package jab;

public class ModuleBot extends Module {
    private SpinningRadar spinningRadar = new SpinningRadar(this);

    public void useSpinningRadar() {
        spinningRadar.lock();
    }
}