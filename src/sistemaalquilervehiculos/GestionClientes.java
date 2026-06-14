/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaalquilervehiculos;

import java.util.ArrayList;

// Gestiona las operaciones de clientes
public class GestionClientes {

    private ArrayList<Cliente> listaClientes;

    public GestionClientes() {
        listaClientes = new ArrayList<>();
    }

    // Agrega un cliente
    public boolean agregarCliente(Cliente cliente) {

        try {

            if (cliente == null) {
                return false;
            }

            if (existeDni(cliente.getDni())) {
                return false;
            }

            listaClientes.add(cliente);
            return true;

        } catch (Exception e) {

            System.out.println("Error al agregar cliente.");
            return false;
        }
    }

    // Verifica si existe un DNI
    public boolean existeDni(String dni) {

        for (Cliente c : listaClientes) {

            if (c.getDni().equals(dni)) {
                return true;
            }
        }

        return false;
    }

    // Búsqueda normal
    public Cliente buscarCliente(String dni) {

        for (Cliente c : listaClientes) {

            if (c.getDni().equals(dni)) {
                return c;
            }
        }

        return null;
    }

    // Método sobrecargado
    public Cliente buscarCliente(String dni,
                                 boolean mostrarMensaje) {

        Cliente cliente = buscarCliente(dni);

        if (mostrarMensaje) {

            if (cliente != null) {
                System.out.println("Cliente encontrado.");
            } else {
                System.out.println("Cliente no encontrado.");
            }
        }

        return cliente;
    }

    // Elimina un cliente
    public boolean eliminarCliente(String dni) {

        try {

            Cliente cliente = buscarCliente(dni);

            if (cliente != null) {

                listaClientes.remove(cliente);
                return true;
            }

            return false;

        } catch (Exception e) {

            System.out.println("Error al eliminar cliente.");
            return false;
        }
    }

    // Ejemplo de polimorfismo
    public void mostrarCliente(String dni) {

        Cliente cliente = buscarCliente(dni);

        if (cliente != null) {

            Persona persona = cliente;

            persona.mostrarDatos();
        }
    }

    public ArrayList<Cliente> getListaClientes() {
        return listaClientes;
    }
}