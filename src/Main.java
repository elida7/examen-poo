import javax.swing.UIManager;
import javax.swing.plaf.nimbus.NimbusLookAndFeel;
import view.VentanaPrincipal;

/**
 * Clase principal del programa
 * Sistema de gestión de vehículos con patrones de diseño
 *
 */
public class Main {
    public static void main(String[] args) {
        try {
            // Configurar Look and Feel moderno
            UIManager.setLookAndFeel(new NimbusLookAndFeel());
        } catch (Exception e) {
            System.err.println("Error al configurar Look and Feel: " + e.getMessage());
        }

        // Crear y mostrar ventana principal
        java.awt.EventQueue.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setVisible(true);
        });
    }
}
