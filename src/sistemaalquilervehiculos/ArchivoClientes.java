/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaalquilervehiculos;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.ArrayList;

// Maneja el almacenamiento de clientes
public class ArchivoClientes {

    private static final String ARCHIVO = "clientes.txt";

    // Guarda la lista de clientes
    public void guardarClientes(
            ArrayList<Cliente> listaClientes) {

        try (PrintWriter pw = new PrintWriter(
                new FileWriter(ARCHIVO))) {

            for (Cliente c : listaClientes) {

                pw.println(
                        c.getCodigo() + ";" +
                        c.getDni() + ";" +
                        c.getNombres() + ";" +
                        c.getTelefono() + ";" +
                        c.getDireccion()
                );
            }

        } catch (IOException e) {

            System.out.println(
                    "Error al guardar clientes");
        }
    }
}
