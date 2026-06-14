package sistemaalquilervehiculos;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class DialogRegistrarAlquiler extends JDialog {

    public DialogRegistrarAlquiler(Frame parent, GestionClientes gc,
                                    GestionVehiculos gv, GestionAlquileres ga) {
        super(parent, "Registrar Alquiler", true);
        setSize(400, 380);
        setLocationRelativeTo(parent);
        setLayout(new GridLayout(8, 2, 5, 5));

        add(new JLabel("Código Alquiler:"));
        JTextField txtCodigo = new JTextField();
        add(txtCodigo);

        add(new JLabel("DNI del Cliente:"));
        JTextField txtDni = new JTextField();
        add(txtDni);

        // Mostrar vehículos disponibles en un combo
        add(new JLabel("Vehículo disponible:"));
        JComboBox<String> comboVehiculos = new JComboBox<>();
        for (Vehiculo v : gv.getListaVehiculos()) {
            if (v.isDisponible()) {
                comboVehiculos.addItem(v.getCodigo() + " - " + v.getMarca() + " " + v.getModelo());
            }
        }
        add(comboVehiculos);

        add(new JLabel("Fecha Salida (AAAA-MM-DD):"));
        JTextField txtSalida = new JTextField();
        add(txtSalida);

        add(new JLabel("Fecha Devolución (AAAA-MM-DD):"));
        JTextField txtDevolucion = new JTextField();
        add(txtDevolucion);

        add(new JLabel("Total calculado:"));
        JLabel lblTotal = new JLabel("S/ 0.00");
        add(lblTotal);

        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");
        add(btnGuardar);
        add(btnCancelar);

        btnCancelar.addActionListener(e -> dispose());

        btnGuardar.addActionListener(e -> {
            String codigo = txtCodigo.getText().trim();
            String dni = txtDni.getText().trim();

            if (codigo.isEmpty() || dni.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Código y DNI son obligatorios.");
                return;
            }

            Cliente cliente = gc.buscarCliente(dni);
            if (cliente == null) {
                JOptionPane.showMessageDialog(this, "Cliente no encontrado.");
                return;
            }

            if (comboVehiculos.getItemCount() == 0) {
                JOptionPane.showMessageDialog(this, "No hay vehículos disponibles.");
                return;
            }

            String seleccion = (String) comboVehiculos.getSelectedItem();
            String codVehiculo = seleccion.split(" - ")[0];
            Vehiculo vehiculo = gv.buscarVehiculo(codVehiculo);

            if (vehiculo == null || !vehiculo.isDisponible()) {
                JOptionPane.showMessageDialog(this, "Vehículo no disponible.");
                return;
            }

            LocalDate salida, devolucion;
            try {
                salida = LocalDate.parse(txtSalida.getText().trim());
                devolucion = LocalDate.parse(txtDevolucion.getText().trim());
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this, "Formato de fecha inválido. Use AAAA-MM-DD.");
                return;
            }

            if (!Validaciones.validarFechas(salida, devolucion)) {
                JOptionPane.showMessageDialog(this, "La fecha de devolución debe ser posterior a la de salida.");
                return;
            }

            Alquiler alquiler = new Alquiler(codigo, cliente, vehiculo, salida, devolucion);
            ga.registrarAlquiler(alquiler);
            lblTotal.setText("S/ " + alquiler.getTotal());
            JOptionPane.showMessageDialog(this,
                "Alquiler registrado.\nTotal: S/ " + alquiler.getTotal());
            dispose();
        });
    }
}
