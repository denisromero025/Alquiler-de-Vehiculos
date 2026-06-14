package sistemaalquilervehiculos;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class DialogRegistrarDevolucion extends JDialog {

    public DialogRegistrarDevolucion(Frame parent, GestionAlquileres ga) {
        super(parent, "Registrar Devolución", true);
        setSize(350, 180);
        setLocationRelativeTo(parent);
        setLayout(new GridLayout(3, 2, 5, 5));

        add(new JLabel("Código de Alquiler:"));
        JTextField txtCodigo = new JTextField();
        add(txtCodigo);

        JButton btnDevolver = new JButton("Registrar Devolución");
        JButton btnCancelar = new JButton("Cancelar");
        add(btnDevolver);
        add(btnCancelar);

        btnCancelar.addActionListener(e -> dispose());

        btnDevolver.addActionListener(e -> {
            String codigo = txtCodigo.getText().trim();
            if (codigo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese el código del alquiler.");
                return;
            }
            boolean ok = ga.registrarDevolucion(codigo, LocalDate.now());
            if (ok) {
                JOptionPane.showMessageDialog(this, "Vehículo devuelto correctamente.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Alquiler no encontrado.");
            }
        });
    }
}
