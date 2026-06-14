package sistemaalquilervehiculos;

import javax.swing.*;
import java.awt.*;

public class DialogRegistrarVehiculo extends JDialog {

    public DialogRegistrarVehiculo(Frame parent, GestionVehiculos gv) {
        super(parent, "Registrar Vehículo", true);
        setSize(380, 420);
        setLocationRelativeTo(parent);
        setLayout(new GridLayout(10, 2, 5, 5));

        add(new JLabel("Código:"));
        JTextField txtCodigo = new JTextField();
        add(txtCodigo);

        add(new JLabel("Placa:"));
        JTextField txtPlaca = new JTextField();
        add(txtPlaca);

        add(new JLabel("VIN (17 caracteres):"));
        JTextField txtVin = new JTextField();
        add(txtVin);

        add(new JLabel("Marca:"));
        JTextField txtMarca = new JTextField();
        add(txtMarca);

        add(new JLabel("Modelo:"));
        JTextField txtModelo = new JTextField();
        add(txtModelo);

        add(new JLabel("Año:"));
        JTextField txtAnio = new JTextField();
        add(txtAnio);

        add(new JLabel("Color:"));
        JTextField txtColor = new JTextField();
        add(txtColor);

        add(new JLabel("Precio por día (S/):"));
        JTextField txtPrecio = new JTextField();
        add(txtPrecio);

        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");
        add(btnGuardar);
        add(btnCancelar);

        btnCancelar.addActionListener(e -> dispose());

        btnGuardar.addActionListener(e -> {
            String codigo = txtCodigo.getText().trim();
            String placa = txtPlaca.getText().trim();
            String vin = txtVin.getText().trim();
            String marca = txtMarca.getText().trim();
            String modelo = txtModelo.getText().trim();
            String color = txtColor.getText().trim();

            if (codigo.isEmpty() || placa.isEmpty() || vin.isEmpty()
                    || marca.isEmpty() || modelo.isEmpty() || color.isEmpty()
                    || txtAnio.getText().trim().isEmpty() || txtPrecio.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.");
                return;
            }

            if (gv.existePlaca(placa)) {
                JOptionPane.showMessageDialog(this, "La placa ya está registrada.");
                return;
            }

            if (!Validaciones.validarVin(vin)) {
                JOptionPane.showMessageDialog(this, "VIN inválido (17 caracteres, sin I, O, Q).");
                return;
            }

            if (gv.existeVin(vin)) {
                JOptionPane.showMessageDialog(this, "El VIN ya está registrado.");
                return;
            }

            int anio;
            double precio;
            try {
                anio = Integer.parseInt(txtAnio.getText().trim());
                precio = Double.parseDouble(txtPrecio.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Año y precio deben ser numéricos.");
                return;
            }

            if (!Validaciones.validarPrecio(precio)) {
                JOptionPane.showMessageDialog(this, "El precio debe ser mayor a 0.");
                return;
            }

            Vehiculo vehiculo = new Vehiculo(codigo, placa, vin, marca, modelo, anio, color, precio, true);
            gv.agregarVehiculo(vehiculo);
            JOptionPane.showMessageDialog(this, "Vehículo registrado correctamente.");
            dispose();
        });
    }
}
