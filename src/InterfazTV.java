import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class InterfazTV extends JFrame {
    private Televisor miTV;
    private JPanel panelPantalla;
    private JLabel lblEstadoPantalla, lblInfoTV;
    private JTextField txtCanalDirecto;

    public InterfazTV() {
        miTV = new Televisor(); // Instanciamos el objeto de la clase Televisor

        setTitle("Control de Televisor - POO");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(1, 2, 10, 10)); // Divide la ventana en 2 partes iguales

        // --- PANTALLA DEL TELEVISOR (Izquierda) ---
        panelPantalla = new JPanel(new GridBagLayout());
        panelPantalla.setBackground(Color.BLACK); // Apagado por defecto

        lblEstadoPantalla = new JLabel("PANTALLA APAGADA");
        lblEstadoPantalla.setForeground(Color.DARK_GRAY);
        lblEstadoPantalla.setFont(new Font("Arial", Font.BOLD, 18));

        lblInfoTV = new JLabel("");
        lblInfoTV.setForeground(Color.WHITE);
        lblInfoTV.setFont(new Font("Arial", Font.PLAIN, 14));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0; gbc.insets = new Insets(10, 10, 10, 10);
        panelPantalla.add(lblEstadoPantalla, gbc);
        gbc.gridy = 1;
        panelPantalla.add(lblInfoTV, gbc);

        add(panelPantalla);

        // --- CONTROL REMOTO (Derecha) ---
        JPanel panelControl = new JPanel(new BorderLayout(10, 10));
        panelControl.setBorder(BorderFactory.createTitledBorder("Control Remoto"));

        JButton btnPower = new JButton("POWER (On/Off)");
        btnPower.setBackground(Color.RED);
        btnPower.setForeground(Color.WHITE);
        btnPower.setFont(new Font("Arial", Font.BOLD, 12));
        panelControl.add(btnPower, BorderLayout.NORTH);

        JPanel panelBotonesCentrales = new JPanel(new GridLayout(3, 2, 5, 5));
        JButton btnSubirCanal = new JButton("CH +");
        JButton btnBajarCanal = new JButton("CH -");
        JButton btnSubirVol = new JButton("VOL +");
        JButton btnBajarVol = new JButton("VOL -");

        panelBotonesCentrales.add(btnSubirCanal);
        panelBotonesCentrales.add(btnSubirVol);
        panelBotonesCentrales.add(btnBajarCanal);
        panelBotonesCentrales.add(btnBajarVol);
        panelControl.add(panelBotonesCentrales, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel(new FlowLayout());
        panelInferior.add(new JLabel("Canal:"));
        txtCanalDirecto = new JTextField(3);
        JButton btnIrCanal = new JButton("OK");
        panelInferior.add(txtCanalDirecto);
        panelInferior.add(btnIrCanal);
        panelControl.add(panelInferior, BorderLayout.SOUTH);

        add(panelControl);

        // --- ENLACE DE BOTONES CON LA LÓGICA DE TELEVISOR ---
        btnPower.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                miTV.encenderApagar();
                actualizarPantalla();
            }
        });

        btnSubirCanal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                miTV.subirCanal();
                actualizarPantalla();
            }
        });

        btnBajarCanal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                miTV.bajarCanal();
                actualizarPantalla();
            }
        });

        btnSubirVol.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                miTV.subirVolumen();
                actualizarPantalla();
            }
        });

        btnBajarVol.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                miTV.bajarVolumen();
                actualizarPantalla();
            }
        });

        btnIrCanal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int numCanal = Integer.parseInt(txtCanalDirecto.getText());
                    miTV.cambiarCanalDirecto(numCanal);
                    actualizarPantalla();
                    txtCanalDirecto.setText("");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Escribe un número de canal válido.");
                }
            }
        });
    }

    private void actualizarPantalla() {
        if (miTV.isEncendido()) {
            panelPantalla.setBackground(new Color(30, 144, 255)); // Azul eléctrico al encender
            lblEstadoPantalla.setText("TV ENCENDIDO");
            lblEstadoPantalla.setForeground(Color.WHITE);
            lblInfoTV.setText("Canal: " + miTV.getCanal() + "  |  Volumen: " + miTV.getVolumen() + "%");
        } else {
            panelPantalla.setBackground(Color.BLACK); // Apagado
            lblEstadoPantalla.setText("PANTALLA APAGADA");
            lblEstadoPantalla.setForeground(Color.DARK_GRAY);
            lblInfoTV.setText("");
        }
        repaint();
    }
}