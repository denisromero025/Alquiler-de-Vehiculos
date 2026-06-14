package sistemaalquilervehiculos;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    static GestionClientes gc = new GestionClientes();
    static GestionVehiculos gv = new GestionVehiculos();
    static GestionAlquileres ga = new GestionAlquileres();

    public VentanaPrincipal() {
        setTitle("Sistema de Alquiler de Vehículos");
        setSize(400, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(9, 1, 5, 5));

        JLabel titulo = new JLabel("MENU PRINCIPAL", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        add(titulo);

        JButton btnRegistrarCliente   = new JButton("1. Registrar Cliente");
        JButton btnRegistrarVehiculo  = new JButton("2. Registrar Vehículo");
        JButton btnBuscarVehiculo     = new JButton("3. Buscar Vehículo");
        JButton btnRegistrarAlquiler  = new JButton("4. Registrar Alquiler");
        JButton btnRegistrarDevolucion= new JButton("5. Registrar Devolución");
        JButton btnReporteClientes    = new JButton("6. Reporte Clientes");
        JButton btnReporteVehiculos   = new JButton("7. Reporte Vehículos");
        JButton btnReporteAlquileres  = new JButton("8. Reporte Alquileres");

        add(btnRegistrarCliente);
        add(btnRegistrarVehiculo);
        add(btnBuscarVehiculo);
        add(btnRegistrarAlquiler);
        add(btnRegistrarDevolucion);
        add(btnReporteClientes);
        add(btnReporteVehiculos);
        add(btnReporteAlquileres);

        btnRegistrarCliente.addActionListener(e ->
            new DialogRegistrarCliente(this, gc).setVisible(true));

        btnRegistrarVehiculo.addActionListener(e ->
            new DialogRegistrarVehiculo(this, gv).setVisible(true));

        btnBuscarVehiculo.addActionListener(e ->
            new DialogBuscarVehiculo(this, gv).setVisible(true));

        btnRegistrarAlquiler.addActionListener(e ->
            new DialogRegistrarAlquiler(this, gc, gv, ga).setVisible(true));

        btnRegistrarDevolucion.addActionListener(e ->
            new DialogRegistrarDevolucion(this, ga).setVisible(true));

        btnReporteClientes.addActionListener(e ->
            new DialogReporteClientes(this, gc).setVisible(true));

        btnReporteVehiculos.addActionListener(e ->
            new DialogReporteVehiculos(this, gv).setVisible(true));

        btnReporteAlquileres.addActionListener(e ->
            new DialogReporteAlquileres(this, ga).setVisible(true));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}
