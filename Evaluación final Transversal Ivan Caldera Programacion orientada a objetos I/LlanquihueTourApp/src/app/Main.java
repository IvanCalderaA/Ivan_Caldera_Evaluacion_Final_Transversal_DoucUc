package app;
import data.*;
import ui.VentanaPrincipal;
import javax.swing.*;
import java.nio.file.Path;
public class Main {
    public static void main(String[] args) {
        GestorEntidades gestor = new GestorEntidades();
        try { new CargadorTxt().cargar(gestor, Path.of("data")); }
        catch (java.io.IOException ex) { JOptionPane.showMessageDialog(null, ex.getMessage(), "Error de carga", JOptionPane.ERROR_MESSAGE); return; }
        SwingUtilities.invokeLater(() -> new VentanaPrincipal(gestor).setVisible(true));
    }
}
