import jab.RobotBase;
import jab.RobotInfo;
import jab.module.Module;
import jab.module.Targeting;

public class Main extends RobotBase {

    private Module bot;
    private Targeting targeting;

    @Override
    public void run() {
        bot = new Module(this);
        targeting = new Targeting(this);
        ReactiveRadarModule radarModule = new ReactiveRadarModule(bot, targeting);

        // Implement logic to run the robot
    }

    @Override
    public void onScannedRobot(RobotInfo robotInfo) {
        targeting.update(robotInfo);
    }
}