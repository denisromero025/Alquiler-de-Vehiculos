/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaalquilervehiculos;

// Clase que representa un vehículo
public class Vehiculo {

    // Contador de vehículos registrados
    private static int totalVehiculos = 0;

    private String codigo;
    private String placa;
    private String vin;
    private String marca;
    private String modelo;
    private int anio;
    private String color;
    private double precioDia;
    private boolean disponible;

    // Relación de composición
    private InformacionTecnica informacionTecnica;

    public Vehiculo() {
        totalVehiculos++;
    }

    // Constructor principal
    public Vehiculo(String codigo, String placa, String vin,
                    String marca, String modelo,
                    int anio, String color,
                    double precioDia,
                    boolean disponible) {

        this.codigo = codigo;
        this.placa = placa;
        this.vin = vin;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.color = color;
        this.precioDia = precioDia;
        this.disponible = disponible;

        // Información por defecto
        this.informacionTecnica =
                new InformacionTecnica("No registrado",
                                       "No registrado");

        totalVehiculos++;
    }

    // Constructor sobrecargado
    public Vehiculo(String codigo,
                    String placa,
                    String marca) {

        this.codigo = codigo;
        this.placa = placa;
        this.marca = marca;

        this.vin = "";
        this.modelo = "";
        this.color = "";
        this.anio = 0;
        this.precioDia = 0;
        this.disponible = true;

        this.informacionTecnica =
                new InformacionTecnica("No registrado",
                                       "No registrado");

        totalVehiculos++;
    }

    // Clase anidada estática
    public static class InformacionTecnica {

        private String motor;
        private String combustible;

        public InformacionTecnica(String motor,
                                  String combustible) {
            this.motor = motor;
            this.combustible = combustible;
        }

        public String getMotor() {
            return motor;
        }

        public void setMotor(String motor) {
            this.motor = motor;
        }

        public String getCombustible() {
            return combustible;
        }

        public void setCombustible(String combustible) {
            this.combustible = combustible;
        }
    }

    // Método estático
    public static int getTotalVehiculos() {
        return totalVehiculos;
    }

    public InformacionTecnica getInformacionTecnica() {
        return informacionTecnica;
    }

    public void setInformacionTecnica(
            InformacionTecnica informacionTecnica) {
        this.informacionTecnica = informacionTecnica;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getVin() {
        return vin;
    }

    public void setVin(String vin) {
        this.vin = vin;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getPrecioDia() {
        return precioDia;
    }

    public void setPrecioDia(double precioDia) {
        this.precioDia = precioDia;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}