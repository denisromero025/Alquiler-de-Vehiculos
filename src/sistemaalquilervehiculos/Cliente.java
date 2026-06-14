/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaalquilervehiculos;

// Cliente hereda de Persona
public class Cliente extends Persona {

    // Contador de clientes creados
    private static int totalClientes = 0;

    private String dni;
    private String telefono;
    private String direccion;

    public Cliente() {
        super();
        totalClientes++;
    }

    // Constructor principal
    public Cliente(String codigo, String dni, String nombres,
                   String telefono, String direccion) {

        super(codigo, nombres);

        this.dni = dni;
        this.telefono = telefono;
        this.direccion = direccion;

        totalClientes++;
    }

    // Constructor sobrecargado
    public Cliente(String codigo, String nombres) {

        super(codigo, nombres);

        this.dni = "";
        this.telefono = "";
        this.direccion = "";

        totalClientes++;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    // Método estático
    public static int getTotalClientes() {
        return totalClientes;
    }

    // Implementación del método abstracto
    @Override
    public void mostrarDatos() {
        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombres);
        System.out.println("DNI: " + dni);
        System.out.println("Teléfono: " + telefono);
        System.out.println("Dirección: " + direccion);
    }
}