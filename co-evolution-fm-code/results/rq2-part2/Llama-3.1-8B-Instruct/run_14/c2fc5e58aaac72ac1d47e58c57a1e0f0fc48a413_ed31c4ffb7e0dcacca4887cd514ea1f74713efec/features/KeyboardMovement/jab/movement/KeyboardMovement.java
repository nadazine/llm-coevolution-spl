package jab.movement;
import jab.module.Module;

public class KeyboardMovement {

    public void moveNext() {
		        // Keep moving
		        System.out.println("Move");
	        return;
        System.out.println(" latest");
	}

    public void movePrev() {
	        try { Thread.sleep(10); }
	        catch (InterruptedException e) { }
	        System.out.println("Prev mov");
	        return;
        System.out.println(" previous");
    }
}