import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {

    	UIManager.put("Panel.background", new Color(245,240,255));
    	UIManager.put("OptionPane.background", new Color(245,240,255));
    	UIManager.put("Label.foreground", new Color(70,50,100));

    	UIManager.put("Button.background", new Color(255,182,193));
    	UIManager.put("Button.foreground", new Color(70,50,100));

    	UIManager.put("TextField.background", Color.WHITE);
    	UIManager.put("TextField.foreground", new Color(70,50,100));

        new ui.LoginUI();
    }
}