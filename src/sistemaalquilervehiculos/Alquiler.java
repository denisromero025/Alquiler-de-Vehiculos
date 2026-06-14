/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaalquilervehiculos;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

// Clase que representa un alquiler
public class Alquiler {

    // Contador de alquileres
    private static int totalAlquileres = 0;

    private String codigo;

    // Relación de agregación
    private Cliente cliente;
    private Vehiculo vehiculo;

    private LocalDate fechaSalida;
    private LocalDate fechaDevolucion;

    private int dias;
    private double total;
    private LocalDate fechaDevolucionReal;
    private boolean devuelto;

    public Alquiler() {
        totalAlquileres++;
    }

    // Constructor principal
    public Alquiler(String codigo,
                    Cliente cliente,
                    Vehiculo vehiculo,
                    LocalDate fechaSalida,
                    LocalDate fechaDevolucion) {

        this.codigo = codigo;
        this.cliente = cliente;
        this.vehiculo = vehiculo;
        this.fechaSalida = fechaSalida;
        this.fechaDevolucion = fechaDevolucion;

        this.devuelto = false;

        calcularTotal();

        totalAlquileres++;
    }

    // Constructor sobrecargado
    public Alquiler(String codigo,
                    Cliente cliente,
                    Vehiculo vehiculo) {

        this.codigo = codigo;
        this.cliente = cliente;
        this.vehiculo = vehiculo;

        this.fechaSalida = LocalDate.now();
        this.fechaDevolucion = LocalDate.now();

        this.devuelto = false;

        calcularTotal();

        totalAlquileres++;
    }

    // Calcula el monto total
    public void calcularTotal() {

        dias = (int) ChronoUnit.DAYS.between(
                fechaSalida,
                fechaDevolucion);

        total = dias * vehiculo.getPrecioDia();
    }

    // Método sobrecargado
    public void calcularTotal(double descuento) {

        dias = (int) ChronoUnit.DAYS.between(
                fechaSalida,
                fechaDevolucion);

        total = (dias * vehiculo.getPrecioDia()) - descuento;
    }

    // Registrar devolución
    public void registrarDevolucion(LocalDate fechaReal) {

        fechaDevolucionReal = fechaReal;

        devuelto = true;

        vehiculo.setDisponible(true);
    }

    public boolean isDevuelto() {
        return devuelto;
    }

    public LocalDate getFechaDevolucionReal() {
        return fechaDevolucionReal;
    }

    // Método estático
    public static int getTotalAlquileres() {
        return totalAlquileres;
    }

    public String getCodigo() {
        return codigo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public int getDias() {
        return dias;
    }

    public double getTotal() {
        return total;
    }
}