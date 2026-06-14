/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaalquilervehiculos;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.ArrayList;

// Maneja el almacenamiento de alquileres
public class ArchivoAlquileres {

    private static final String ARCHIVO =
            "alquileres.txt";

    // Guarda la lista de alquileres
    public void guardarAlquileres(
            ArrayList<Alquiler> listaAlquileres) {

        try (PrintWriter pw = new PrintWriter(
                new FileWriter(ARCHIVO))) {

            for (Alquiler a : listaAlquileres) {

                pw.println(

                        a.getCodigo() + ";" +

                        a.getCliente().getCodigo() + ";" +

                        a.getVehiculo().getCodigo() + ";" +

                        a.getFechaSalida() + ";" +

                        a.getFechaDevolucion() + ";" +

                        a.getDias() + ";" +

                        a.getTotal() + ";" +

                        a.isDevuelto()
                );
            }

        } catch (IOException e) {

            System.out.println(
                    "Error al guardar alquileres");
        }
    }
}