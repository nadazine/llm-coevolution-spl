public ModuleBot() {
        // Query the property file for information about the movement and gun instances to enable
        // and disable the RandomTargeting
        selectedSelectEnemy = new RandomSelectEnemy(this);
    }

    public class RandomSelectEnemy extends SelectEnemy {
        // At the moment this is just randomly selecting a bot from the scan.
        // Orders of preference of target engagement should probably be changed and set in order
        // from most energy plane , Factors, closest, etc for target preference
        
        public void select() {
            // decision based purely on randomly selecting bot to target

            iterator = bot.botsInfo.values().iterator();
            if (iterator.hasNext()) {
                return iterator.next();
            } else {
                return null;
            }
        }
    }