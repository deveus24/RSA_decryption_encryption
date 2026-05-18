import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            RsaGui gui = new RsaGui();
            gui.setVisible(true);
        });
    }
}