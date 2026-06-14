/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaalquilervehiculos;

import java.time.LocalDate;
import java.util.ArrayList;

// Gestiona los alquileres registrados
public class GestionAlquileres {

    private ArrayList<Alquiler> listaAlquileres;

    public GestionAlquileres() {
        listaAlquileres = new ArrayList<>();
    }

    // Registra un nuevo alquiler
    public boolean registrarAlquiler(Alquiler alquiler) {

        try {

            if (alquiler == null) {
                return false;
            }

            if (!alquiler.getVehiculo().isDisponible()) {
                return false;
            }

            alquiler.getVehiculo().setDisponible(false);

            listaAlquileres.add(alquiler);

            return true;

        } catch (Exception e) {

            System.out.println("Error al registrar alquiler.");
            return false;
        }
    }

    // Devuelve un vehículo
    public void devolverVehiculo(String codigoVehiculo) {

        for (Alquiler a : listaAlquileres) {

            if (a.getVehiculo().getCodigo()
                    .equals(codigoVehiculo)) {

                a.getVehiculo()
                        .setDisponible(true);

                break;
            }
        }
    }

    public ArrayList<Alquiler> getListaAlquileres() {
        return listaAlquileres;
    }

    // Busca un alquiler
    public Alquiler buscarAlquiler(String codigo) {

        for (Alquiler a : listaAlquileres) {

            if (a.getCodigo().equals(codigo)) {

                return a;
            }
        }

        return null;
    }

    // Método sobrecargado
    public Alquiler buscarAlquiler(String codigo,
                                   boolean mostrarMensaje) {

        Alquiler alquiler = buscarAlquiler(codigo);

        if (mostrarMensaje) {

            if (alquiler != null) {
                System.out.println("Alquiler encontrado.");
            } else {
                System.out.println("Alquiler no encontrado.");
            }
        }

        return alquiler;
    }

    // Registrar devolución
    public boolean registrarDevolucion(
            String codigoAlquiler,
            LocalDate fechaReal) {

        try {

            Alquiler alquiler =
                    buscarAlquiler(codigoAlquiler);

            if (alquiler == null) {

                return false;
            }

            alquiler.registrarDevolucion(
                    fechaReal);

            return true;

        } catch (Exception e) {

            System.out.println("Error al registrar devolución.");
            return false;
        }
    }

    // Ejemplo de polimorfismo
    public void mostrarClienteDelAlquiler(String codigoAlquiler) {

        Alquiler alquiler = buscarAlquiler(codigoAlquiler);

        if (alquiler != null) {

            Persona persona = alquiler.getCliente();

            persona.mostrarDatos();
        }
    }
}
