import Vista.Ventana;

public class MainVentana {
    public static void main(String[] args) {
        System.out.println("Iniciando interfaz gráfica...");
        javax.swing.SwingUtilities.invokeLater(() -> {
            new Ventana().setVisible(true);
        });
    }
}
