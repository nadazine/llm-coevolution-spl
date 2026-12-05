public class ModuleBot extends Module {
    Radar radar;
    MouseRadar mouseRadar;

    public ModuleBot(Module bot){
        super(bot);
        this.radar = new TheInfinityLockRadar(this);
        this.mouseRadar = new MouseRadar(this);
    }
}