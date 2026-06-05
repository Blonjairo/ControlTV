import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Desplegamos la interfaz del TV
                new InterfazTV().setVisible(true);
            }
        });
    }
}