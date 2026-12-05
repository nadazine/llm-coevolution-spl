from src.core.git_service import GitService

class DataExtractor:
    def __init__(self, project):
        self.git_service = GitService(project)

    def extract_code_to_fm_data(self, commit_one, commit_two):
        return {
            "code_diff": self.git_service.get_diff_between_commits(commit_one, commit_two),
            "fm1": self.git_service.get_fm(commit_one),
            "meta_data": self.git_service.get_metadata(commit_one, commit_two),
        }

    def extract_fm_to_code_data(self, commit_one, commit_two):
        return {
            "meta_data": self.git_service.get_metadata(commit_one, commit_two),
            "project_structure": self.git_service.get_project_structure(commit_one),
            "fm_diff": self.git_service.get_fm_diff(commit_one, commit_two),
            "c1" : """
            package jab.selectEnemy;
            import java.util.Iterator;
            import jab.module.BotInfo;
            import jab.module.Module;
            import jab.module.SelectEnemy;
            
            public class ClosestSelectEnemy extends SelectEnemy {
            
                public ClosestSelectEnemy(Module bot) {
                    super(bot);
                }
            
                public void select() {
                    Iterator<BotInfo> iterator= bot.botsInfo.values().iterator();
                    double minDistance = Double.MAX_VALUE;
                    BotInfo selected = null;
                    while (iterator.hasNext()) {
                        BotInfo e = iterator.next();
                        if ((! e.teammate) && minDistance > e.distance) {
                            selected = e;
                            minDistance = e.distance;
                        }
                    }
                    bot.enemy = selected;
                }
            
            }
            
            // The associated ModuleBot.java in features/ClosestSelectEnemy/jab
            package jab;

            public class ModuleBot extends Module {
                SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
            }
            """
        }
