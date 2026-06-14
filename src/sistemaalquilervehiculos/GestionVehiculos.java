/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaalquilervehiculos;
import java.util.ArrayList;

// Gestiona las operaciones de vehículos
public class GestionVehiculos {

    private ArrayList<Vehiculo> listaVehiculos;

    public GestionVehiculos() {
        listaVehiculos = new ArrayList<>();
    }

    // Agrega un vehículo
    public boolean agregarVehiculo(Vehiculo vehiculo) {

        try {

            if (vehiculo == null) {
                return false;
            }

            if (existeVin(vehiculo.getVin())) {
                return false;
            }

            if (existePlaca(vehiculo.getPlaca())) {
                return false;
            }

            listaVehiculos.add(vehiculo);
            return true;

        } catch (Exception e) {

            System.out.println("Error al agregar vehículo.");
            return false;
        }
    }

    // Verifica si existe un VIN
    public boolean existeVin(String vin) {

        for (Vehiculo v : listaVehiculos) {

            if (v.getVin().equalsIgnoreCase(vin)) {
                return true;
            }
        }

        return false;
    }

    // Verifica si existe una placa
    public boolean existePlaca(String placa) {

        for (Vehiculo v : listaVehiculos) {

            if (v.getPlaca().equalsIgnoreCase(placa)) {
                return true;
            }
        }

        return false;
    }

    // Búsqueda normal
    public Vehiculo buscarVehiculo(String codigo) {

        for (Vehiculo v : listaVehiculos) {

            if (v.getCodigo().equals(codigo)) {
                return v;
            }
        }

        return null;
    }

    // Método sobrecargado
    public Vehiculo buscarVehiculo(String codigo,
                                   boolean disponible) {

        for (Vehiculo v : listaVehiculos) {

            if (v.getCodigo().equals(codigo)
                    && v.isDisponible() == disponible) {

                return v;
            }
        }

        return null;
    }

    // Muestra los vehículos disponibles
    public void mostrarVehiculosDisponibles() {

        for (Vehiculo v : listaVehiculos) {

            if (v.isDisponible()) {

                System.out.println(
                        v.getCodigo() + " - "
                        + v.getMarca() + " "
                        + v.getModelo());
            }
        }
    }

    // Método alternativo para mostrar disponibles
    public void getVehiculosDisponibles() {

        for (Vehiculo v : listaVehiculos) {

            if (v.isDisponible()) {

                System.out.println(
                        v.getCodigo()
                        + " "
                        + v.getMarca()
                        + " "
                        + v.getModelo());
            }
        }
    }

    public ArrayList<Vehiculo> getListaVehiculos() {
        return listaVehiculos;
    }
}