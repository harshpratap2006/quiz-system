import ui.MainFrame;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Thread-safe Swing initialization
        SwingUtilities.invokeLater(() -> new MainFrame());
    }
}
