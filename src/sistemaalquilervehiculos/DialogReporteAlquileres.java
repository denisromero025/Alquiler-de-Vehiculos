package sistemaalquilervehiculos;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DialogReporteAlquileres extends JDialog {

    public DialogReporteAlquileres(Frame parent, GestionAlquileres ga) {
        super(parent, "Reporte de Alquileres", true);
        setSize(700, 300);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        String[] columnas = {"Código", "Cliente", "Vehículo", "F. Salida", "F. Devolución", "Días", "Total", "Devuelto"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for (Alquiler a : ga.getListaAlquileres()) {
            modelo.addRow(new Object[]{
                a.getCodigo(),
                a.getCliente().getNombres(),
                a.getVehiculo().getMarca() + " " + a.getVehiculo().getModelo(),
                a.getFechaSalida(),
                a.getFechaDevolucion(),
                a.getDias(),
                "S/ " + a.getTotal(),
                a.isDevuelto() ? "Sí" : "No"
            });
        }

        JTable tabla = new JTable(modelo);
        tabla.setEnabled(false);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(e -> dispose());
        add(btnCerrar, BorderLayout.SOUTH);
    }
}
