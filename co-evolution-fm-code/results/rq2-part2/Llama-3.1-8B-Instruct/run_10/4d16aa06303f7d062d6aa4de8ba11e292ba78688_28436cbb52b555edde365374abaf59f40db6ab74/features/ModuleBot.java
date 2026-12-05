package jab;

 import jab.module.SelectEnemy;
 import features.LastScannedSelectEnemy.jab.selectEnemy.LastScannedSelectEnemy;
 import features.LeaderSelectEnemy.jab.selectEnemy.LeaderSelectEnemy;
 import features.StrongestSelectEnemy.jab.selectEnemy.StrongestSelectEnemy;
 import features.WeakestSelectEnemy.jab.selectEnemy.WeakestSelectEnemy;
 public class ModuleBot extends Module {
     SelectEnemy selectedSelectEnemy = null;
     @Override
     public SelectEnemy getSelectEnemy() {
         // Changed to selecit the best select enemy
         if (botsInfo != null) {
             shortestDistance = 0;
             if ((selectedSelectEnemy == null) || !(selectedSelectEnemy instanceof LastScannedSelectEnemy)) {
                 squadMember.add(new LastScannedSelectEnemy(this));
             }
             // Removed and added new SelectEnemy
             if (!(selectedSelectEnemy instanceof StrongestSelectEnemy) && !(selectedSelectEnemy instanceof LeaderSelectEnemy) && !(selectedSelectEnemy instanceof WeakestSelectEnemy)) {
                 squadMember.add(new StrongestSelectEnemy(this));
                 squadMember.add(new LeaderSelectEnemy(this));
                 squadMember.add(new WeakestSelectEnemy(this));
             }
             // Remove a SelectEnemy if already selected
             for (Object obj : squadMember) {
                 SelectEnemy e = (SelectEnemy) obj;
                 if ((e == selectedSelectEnemy && selectedSelectEnemy.isSelected()) && (e instanceof WeakestSelectEnemy)) {
                     squadMember.remove(obj);
                 }
             } 
             // Return the best select enemy based on the values specified in the model.xml
             if (allOtherInstancesAre(finalTheSame())) {
                 selectedSelectEnemy = (SelectEnemy) squadMember.get(0);
             } else {
                 // select the best one
                 if (selectedSelectEnemy == null) {
                     selectedSelectEnemy = (SelectEnemy) squadMember.get(0);
                 } else {
                     double MaxPtrValue = 0;
                     SelectEnemy bestSelected = null;
                     boolean isAlreadyOneSelected = false;
                     // if there are multiple SelectEnemy, then return the last one selected
                     for (Object obj : squadMember) {
                         SelectEnemy s = (SelectEnemy) obj;
                         if ((s.isSelected()) && ((s instanceof LastScannedSelectEnemy) && (LastScannedSelectEnemy.isSelected()))) {
                             bestSelected = s;
                             isAlreadyOneSelected = true;
                         }
                     } 
                     // Loop over the available movement algorithms to select the best one
                     for (Object obj : squadMember) {
                         SelectEnemy s = (SelectEnemy) obj;
                         // select the best one
                         if ((!s.isSelected()) && (bestSelected == null || (s.getPtrValue() > bestSelected.getPtrValue()))) {
                             selectedSelectEnemy = s;
                             bestSelected = s;
                         }
                     }
                     // If no valid select enemy is available, use the first available (Tightest)
                     if (bestSelected == null) {
                         selectedSelectEnemy = (SelectEnemy) squadMember.get(0);
                     }
                 }
             }
         }
         return selectedSelectEnemy;
     }

}