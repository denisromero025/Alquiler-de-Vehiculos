/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaalquilervehiculos;

import java.time.LocalDate;

// Clase de validaciones del sistema
public class Validaciones {

    // Valida DNI de 8 dígitos
    public static boolean validarDni(String dni) {
        return dni.matches("\\d{8}");
    }

    // Valida teléfono de 9 dígitos
    public static boolean validarTelefono(String telefono) {
        return telefono.matches("\\d{9}");
    }

    // Valida VIN de 17 caracteres
    public static boolean validarVin(String vin) {

        if (vin.length() != 17) {
            return false;
        }

        if (vin.contains("I")
                || vin.contains("O")
                || vin.contains("Q")) {
            return false;
        }

        return true;
    }

    // Valida precio positivo
    public static boolean validarPrecio(double precio) {
        return precio > 0;
    }

    // Valida que la devolución sea posterior
    public static boolean validarFechas(
            LocalDate salida,
            LocalDate devolucion) {

        return devolucion.isAfter(salida);
    }
}