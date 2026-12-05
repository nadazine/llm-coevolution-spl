package features.ModifiedNewFeatureAndClass2.jab;
import jab.module.Module;
import jab.module.Feature3;
import jab.module.Feature4;

public class ModifiedNewFeature extends Feature3 {
    Feature4 anotherFeature = new Feature4();
    public ModifiedNewFeature(Module bot) {
        super(bot);
    }
    @Override
    public void modifyModule(Module bot) {
        // Implement modification logic of new feature
    }
}