package sistemaalquilervehiculos;

import javax.swing.*;
import java.awt.*;

public class DialogRegistrarCliente extends JDialog {

    public DialogRegistrarCliente(Frame parent, GestionClientes gc) {
        super(parent, "Registrar Cliente", true);
        setSize(350, 320);
        setLocationRelativeTo(parent);
        setLayout(new GridLayout(7, 2, 5, 5));

        add(new JLabel("Código:"));
        JTextField txtCodigo = new JTextField();
        add(txtCodigo);

        add(new JLabel("DNI (8 dígitos):"));
        JTextField txtDni = new JTextField();
        add(txtDni);

        add(new JLabel("Nombres:"));
        JTextField txtNombres = new JTextField();
        add(txtNombres);

        add(new JLabel("Teléfono (9 dígitos):"));
        JTextField txtTelefono = new JTextField();
        add(txtTelefono);

        add(new JLabel("Dirección:"));
        JTextField txtDireccion = new JTextField();
        add(txtDireccion);

        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");
        add(btnGuardar);
        add(btnCancelar);

        btnCancelar.addActionListener(e -> dispose());

        btnGuardar.addActionListener(e -> {
            String codigo = txtCodigo.getText().trim();
            String dni = txtDni.getText().trim();
            String nombres = txtNombres.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String direccion = txtDireccion.getText().trim();

            if (codigo.isEmpty() || dni.isEmpty() || nombres.isEmpty()
                    || telefono.isEmpty() || direccion.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.");
                return;
            }

            if (!Validaciones.validarDni(dni)) {
                JOptionPane.showMessageDialog(this, "DNI inválido (debe tener 8 dígitos).");
                return;
            }

            if (gc.existeDni(dni)) {
                JOptionPane.showMessageDialog(this, "El DNI ya está registrado.");
                return;
            }

            if (!Validaciones.validarTelefono(telefono)) {
                JOptionPane.showMessageDialog(this, "Teléfono inválido (debe tener 9 dígitos).");
                return;
            }

            Cliente cliente = new Cliente(codigo, dni, nombres, telefono, direccion);
            gc.agregarCliente(cliente);
            JOptionPane.showMessageDialog(this, "Cliente registrado correctamente.");
            dispose();
        });
    }
}
