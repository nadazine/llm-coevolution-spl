package jab.gun;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import jab.module.Module;
import javax.swing.JPanel;

public class MouseClickGun extends Gun {
    private JPanel panel;
    public MouseClickGun(Module bot) {
        super(bot);
    }

    public void shoot() {
        
        // existing mouse click logic is left as it is
    }
}