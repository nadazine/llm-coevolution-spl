*/

/**
 * This Visitor aims at getting a prediction. Based on the past,
 * has somehow higher success rate than linear based targeting.
 * pattern include wide and narrow angle targets.
 */

public class PredictiveTargeting extends Targeting {

    public PredictiveTargeting(ModuleBot bot) {
        super(bot);
    }

    @Override
    public void target() {}

}