public class ModuleBot extends Module {
    Radar selectedRadar;
    public ModuleBot(Module bot) {
        super(bot);
        selectedRadar = new TheInfinityLockRadar(bot);
    }
    ...
}