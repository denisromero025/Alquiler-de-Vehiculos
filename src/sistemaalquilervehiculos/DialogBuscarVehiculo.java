package sistemaalquilervehiculos;

import javax.swing.*;
import java.awt.*;

public class DialogBuscarVehiculo extends JDialog {

    public DialogBuscarVehiculo(Frame parent, GestionVehiculos gv) {
        super(parent, "Buscar Vehículo", true);
        setSize(380, 280);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(5, 5));

        JPanel panelBusqueda = new JPanel(new GridLayout(2, 2, 5, 5));
        panelBusqueda.add(new JLabel("Código del Vehículo:"));
        JTextField txtCodigo = new JTextField();
        panelBusqueda.add(txtCodigo);

        JButton btnBuscar = new JButton("Buscar");
        panelBusqueda.add(new JLabel());
        panelBusqueda.add(btnBuscar);
        add(panelBusqueda, BorderLayout.NORTH);

        JTextArea txtResultado = new JTextArea();
        txtResultado.setEditable(false);
        add(new JScrollPane(txtResultado), BorderLayout.CENTER);

        JButton btnCerrar = new JButton("Cerrar");
        add(btnCerrar, BorderLayout.SOUTH);
        btnCerrar.addActionListener(e -> dispose());

        btnBuscar.addActionListener(e -> {
            String codigo = txtCodigo.getText().trim();
            if (codigo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese un código.");
                return;
            }
            Vehiculo v = gv.buscarVehiculo(codigo);
            if (v == null) {
                txtResultado.setText("Vehículo no encontrado.");
            } else {
                txtResultado.setText(
                    "Código: " + v.getCodigo() + "\n" +
                    "Placa: " + v.getPlaca() + "\n" +
                    "VIN: " + v.getVin() + "\n" +
                    "Marca: " + v.getMarca() + "\n" +
                    "Modelo: " + v.getModelo() + "\n" +
                    "Año: " + v.getAnio() + "\n" +
                    "Color: " + v.getColor() + "\n" +
                    "Precio/día: S/ " + v.getPrecioDia() + "\n" +
                    "Disponible: " + (v.isDisponible() ? "Sí" : "No")
                );
            }
        });
    }
}
