package sistemaalquilervehiculos;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DialogReporteVehiculos extends JDialog {

    public DialogReporteVehiculos(Frame parent, GestionVehiculos gv) {
        super(parent, "Reporte de Vehículos", true);
        setSize(620, 300);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        String[] columnas = {"Código", "Placa", "Marca", "Modelo", "Año", "Color", "Precio/día", "Disponible"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for (Vehiculo v : gv.getListaVehiculos()) {
            modelo.addRow(new Object[]{
                v.getCodigo(), v.getPlaca(), v.getMarca(), v.getModelo(),
                v.getAnio(), v.getColor(), "S/ " + v.getPrecioDia(),
                v.isDisponible() ? "Sí" : "No"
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
