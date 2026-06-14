/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaalquilervehiculos;

// Clase base para las personas del sistema
public abstract class Persona {

    protected String codigo;
    protected String nombres;

    public Persona() {
    }

    // Constructor principal
    public Persona(String codigo, String nombres) {
        this.codigo = codigo;
        this.nombres = nombres;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    // Método que implementarán las clases hijas
    public abstract void mostrarDatos();
}