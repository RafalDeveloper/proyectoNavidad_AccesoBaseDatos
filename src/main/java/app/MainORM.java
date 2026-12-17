package app;
import javax.swing.SwingUtilities;
import vista.VentanaPrincipalORM;
public class MainORM {
    public static void main(String[] args) { SwingUtilities.invokeLater(() -> new VentanaPrincipalORM().setVisible(true)); }
}
