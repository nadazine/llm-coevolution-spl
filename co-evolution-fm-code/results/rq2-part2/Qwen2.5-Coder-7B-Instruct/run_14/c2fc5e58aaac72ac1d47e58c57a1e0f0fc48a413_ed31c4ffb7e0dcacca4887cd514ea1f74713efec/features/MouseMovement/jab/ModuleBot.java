package jab;

public class ModuleBot extends Module {
    KbdMovement kbdMovement;
    public ModuleBot() {
        kbdMovement = new KbdMovement(this);
    }
}

package jab.movement;

import java.awt.event.KeyEvent;
import javax.swing.SwingUtilities;
import jab.Module;

public class KbdMovement extends Module {
    public void run() {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                if (getLastKeyCode() != KeyEvent.VK_UNDEFINED) {
                    Module.updateMovement(getLastKeyCode());
                }
            }
        });
    }
}

package jab;

public class Module {
    static void updateMovement(int keyCode) {
    }
}