package features.ModifiedNewFeatureAndClass1.jab;
import jab.module.Module;
import jab.module.Feature1;
import jab.module.Feature2;

public class ModifiedNewFeature extends Feature1 {
    Feature2 anotherFeature = new Feature2();
    public ModifiedNewFeature(Module bot) {
        super(bot);
    }
    @Override
    public void modifyModule(Module bot) {
        // Implement modification logic of new feature
    }
}