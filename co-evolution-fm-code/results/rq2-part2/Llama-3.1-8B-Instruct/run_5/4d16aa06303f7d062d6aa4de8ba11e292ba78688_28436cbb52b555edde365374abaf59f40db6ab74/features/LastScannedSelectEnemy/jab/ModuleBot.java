public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public void init() {
        //register SelectEnemy with Bod Info Manager and setup in order of priority
                        bodInfoManager.addFeature(features.LastScannedSelectEnemy); //ាក
                        bodInfoManager.addFeature(features.WeakestSelectEnemy);
                        bodInfoManager.addFeature(features.StrongestSelectEnemy);
                        bodInfoManager.addFeature(features.LeaderSelectEnemy); //added
                                        bodInfoManager.selectEnemy(bot);
                        bodInfoManager.setNumberBodInfos(1);
                        bodInfoManager.setNumberOfBotToTrack();

        selectedSelectEnemy = new LastScannedSelectEnemy(this);
    }
}