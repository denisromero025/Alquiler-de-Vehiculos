package sistemaalquilervehiculos;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DialogReporteClientes extends JDialog {

    public DialogReporteClientes(Frame parent, GestionClientes gc) {
        super(parent, "Reporte de Clientes", true);
        setSize(500, 300);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        String[] columnas = {"Código", "DNI", "Nombres", "Teléfono", "Dirección"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for (Cliente c : gc.getListaClientes()) {
            modelo.addRow(new Object[]{
                c.getCodigo(), c.getDni(), c.getNombres(),
                c.getTelefono(), c.getDireccion()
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
