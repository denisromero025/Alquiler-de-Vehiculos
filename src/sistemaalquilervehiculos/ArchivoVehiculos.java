/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaalquilervehiculos;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.ArrayList;

// Maneja el almacenamiento de vehículos
public class ArchivoVehiculos {

    private static final String ARCHIVO = "vehiculos.txt";

    // Guarda la lista de vehículos
    public void guardarVehiculos(
            ArrayList<Vehiculo> listaVehiculos) {

        try (PrintWriter pw = new PrintWriter(
                new FileWriter(ARCHIVO))) {

            for (Vehiculo v : listaVehiculos) {

                pw.println(
                        v.getCodigo() + ";" +
                        v.getPlaca() + ";" +
                        v.getVin() + ";" +
                        v.getMarca() + ";" +
                        v.getModelo() + ";" +
                        v.getAnio() + ";" +
                        v.getColor() + ";" +
                        v.getPrecioDia() + ";" +
                        v.isDisponible()
                );
            }

        } catch (IOException e) {

            System.out.println(
                    "Error al guardar vehículos");
        }
    }

    // Carga los vehículos del archivo
    public ArrayList<Vehiculo> cargarVehiculos() {

        ArrayList<Vehiculo> lista = new ArrayList<>();

        try (BufferedReader br =
                     new BufferedReader(
                             new FileReader(ARCHIVO))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos =
                        linea.split(";");

                Vehiculo v = new Vehiculo(
                        datos[0],
                        datos[1],
                        datos[2],
                        datos[3],
                        datos[4],
                        Integer.parseInt(datos[5]),
                        datos[6],
                        Double.parseDouble(datos[7]),
                        Boolean.parseBoolean(datos[8])
                );

                lista.add(v);
            }

        } catch (IOException e) {

            System.out.println(
                    "Archivo vehículos vacío");
        }

        return lista;
    }
}