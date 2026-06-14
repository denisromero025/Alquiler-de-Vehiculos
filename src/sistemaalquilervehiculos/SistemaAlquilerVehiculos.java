/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemaalquilervehiculos;

import java.time.LocalDate;
import java.util.Scanner;

/**
 *
 * @author alex
 */
public class SistemaAlquilerVehiculos {

    static Scanner leer = new Scanner(System.in);
    

    static GestionClientes gc =
            new GestionClientes();

    static GestionVehiculos gv =
            new GestionVehiculos();

    static GestionAlquileres ga =
            new GestionAlquileres();

    public static void main(String[] args) {

        int opcion;

        do {

            System.out.println("\n====== MENU ======");

            System.out.println("1. Registrar Cliente");
            System.out.println("2. Registrar Vehiculo");
            System.out.println("3. Buscar Vehiculo");
            System.out.println("4. Registrar Alquiler");
            System.out.println("5. Registrar Devolucion");
            System.out.println("6. Reporte Clientes");
            System.out.println("7. Reporte Vehiculos");
            System.out.println("8. Reporte Alquileres");
            System.out.println("9. Salir");

            opcion =
                    Integer.parseInt(
                            leer.nextLine());

            switch(opcion){

                case 1:
                    registrarCliente();
                    break;

                case 2:
                    registrarVehiculo();
                    break;

                case 3:
                    buscarVehiculo();
                    break;

                case 4:
                    registrarAlquiler();
                    break;

                case 5:
                    registrarDevolucion();
                    break;

                case 6:
                    reporteClientes();
                    break;

                case 7:
                    reporteVehiculos();
                    break;

                case 8:
                    reporteAlquileres();
                    break;
            }

        } while(opcion != 9);

    }
   private static void registrarCliente() {

    System.out.println("\n--- REGISTRAR CLIENTE ---");

    System.out.print("Codigo: ");
    String codigo = leer.nextLine();

    String dni;

    do {

        System.out.print("DNI: ");
        dni = leer.nextLine();

        if (!Validaciones.validarDni(dni)) {

            System.out.println(
                    "DNI invalido");
        }

    } while (!Validaciones.validarDni(dni));

    if (gc.existeDni(dni)) {

        System.out.println(
                "DNI ya registrado");

        return;
    }

    System.out.print("Nombres: ");
    String nombres = leer.nextLine();

    String telefono;

    do {

        System.out.print("Telefono: ");
        telefono = leer.nextLine();

    } while (!Validaciones
            .validarTelefono(telefono));

    System.out.print("Direccion: ");
    String direccion = leer.nextLine();

    Cliente cliente = new Cliente(
            codigo,
            dni,
            nombres,
            telefono,
            direccion);

    gc.agregarCliente(cliente);

    System.out.println(
            "Cliente registrado");
}
    private static void reporteClientes() {

    System.out.println(
            "\n--- CLIENTES ---");

    for (Cliente c :
            gc.getListaClientes()) {

        System.out.println(
                c.getCodigo()
                + " - "
                + c.getNombres());
    }
  }

    private static void registrarVehiculo() {

    System.out.println("\n--- REGISTRAR VEHICULO ---");

    System.out.print("Codigo: ");
    String codigo = leer.nextLine();

    System.out.print("Placa: ");
    String placa = leer.nextLine();

    if (gv.existePlaca(placa)) {

        System.out.println(
                "Placa ya registrada");

        return;
    }

    String vin;

    do {

        System.out.print("VIN: ");
        vin = leer.nextLine();

        if (!Validaciones.validarVin(vin)) {

            System.out.println(
                    "VIN invalido");
        }

    } while (!Validaciones.validarVin(vin));

    if (gv.existeVin(vin)) {

        System.out.println(
                "VIN ya registrado");

        return;
    }

    System.out.print("Marca: ");
    String marca = leer.nextLine();

    System.out.print("Modelo: ");
    String modelo = leer.nextLine();

    System.out.print("Anio: ");
    int anio =
            Integer.parseInt(
                    leer.nextLine());

    System.out.print("Color: ");
    String color = leer.nextLine();

    double precio;

    do {

        System.out.print(
                "Precio por dia: ");

        precio =
                Double.parseDouble(
                        leer.nextLine());

    } while (!Validaciones
            .validarPrecio(precio));

    Vehiculo vehiculo =
            new Vehiculo(
                    codigo,
                    placa,
                    vin,
                    marca,
                    modelo,
                    anio,
                    color,
                    precio,
                    true);

    gv.agregarVehiculo(vehiculo);

    System.out.println(
            "Vehiculo registrado");
    }
    private static void buscarVehiculo() {

    System.out.println(
            "\n--- BUSCAR VEHICULO ---");

    System.out.print(
            "Codigo: ");

    String codigo =
            leer.nextLine();

    Vehiculo v =
            gv.buscarVehiculo(codigo);

    if (v == null) {

        System.out.println(
                "Vehiculo no encontrado");

        return;
    }

    System.out.println(
            "Marca: "
            + v.getMarca());

    System.out.println(
            "Modelo: "
            + v.getModelo());

    System.out.println(
            "Disponible: "
            + v.isDisponible());
   }
    private static void registrarAlquiler() {

    System.out.println(
            "\n--- REGISTRAR ALQUILER ---");

    System.out.print(
            "Codigo alquiler: ");

    String codigo =
            leer.nextLine();

    System.out.print(
            "DNI Cliente: ");

    String dni =
            leer.nextLine();

    Cliente cliente =
            gc.buscarCliente(dni);

    if (cliente == null) {

        System.out.println(
                "Cliente no existe");

        return;
    }

    gv.mostrarVehiculosDisponibles();

    System.out.print(
            "Codigo Vehiculo: ");

    String codVehiculo =
            leer.nextLine();

    Vehiculo vehiculo =
            gv.buscarVehiculo(
                    codVehiculo);

    if (vehiculo == null) {

        System.out.println(
                "Vehiculo no existe");

        return;
    }

    if (!vehiculo.isDisponible()) {

        System.out.println(
                "Vehiculo ocupado");

        return;
    }

    System.out.print(
            "Fecha salida (Año/Mes/Día): ");

    java.time.LocalDate salida =
            java.time.LocalDate.parse(
                    leer.nextLine());

    java.time.LocalDate devolucion;

    do {

        System.out.print(
                "Fecha devolucion (Año/Mes/Día): ");

        devolucion =
                java.time.LocalDate.parse(
                        leer.nextLine());

    } while (!Validaciones
            .validarFechas(
                    salida,
                    devolucion));

    Alquiler alquiler =
            new Alquiler(
                    codigo,
                    cliente,
                    vehiculo,
                    salida,
                    devolucion);

    ga.registrarAlquiler(
            alquiler);

    System.out.println(
            "Total: S/ "
            + alquiler.getTotal());

    System.out.println(
            "Alquiler registrado");
   }
    private static void registrarDevolucion() {

    System.out.println(
            "\n--- DEVOLUCION ---");

    System.out.print(
            "Codigo alquiler: ");

    String codigo =
            leer.nextLine();

    boolean ok =
           ga.registrarDevolucion(codigo, LocalDate.now());

    if (ok) {

        System.out.println(
                "Vehiculo devuelto");
    }
    else {

        System.out.println(
                "Alquiler no encontrado");
    }
  }
    private static void reporteVehiculos() {

    System.out.println(
            "\n--- VEHICULOS ---");

    for (Vehiculo v :
            gv.getListaVehiculos()) {

        System.out.println(

                v.getCodigo()
                + " - "
                + v.getMarca()
                + " "
                + v.getModelo()
                + " - "
                + v.isDisponible());
    }
  }
    private static void reporteAlquileres() {

    System.out.println(
            "\n--- ALQUILERES ---");

    for (Alquiler a :
            ga.getListaAlquileres()) {

        System.out.println(

                a.getCodigo()
                + " Cliente: "
                + a.getCliente()
                   .getNombres()

                + " Vehiculo: "
                + a.getVehiculo()
                   .getMarca()

                + " Total: "
                + a.getTotal()

                + " Devuelto: "
                + a.isDevuelto());
    }
  } 
}
