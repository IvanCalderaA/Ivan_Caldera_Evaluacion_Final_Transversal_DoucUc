package model;

import util.Validaciones;

public class Vehiculo implements Registrable {
    private final String patente;
    private String modelo;
    private final int capacidad;

    public Vehiculo(String patente, String modelo, int capacidad) {
        this.patente = Validaciones.textoObligatorio(patente, "patente").toUpperCase(java.util.Locale.ROOT);
        setModelo(modelo);
        if (capacidad <= 0) throw new IllegalArgumentException("La capacidad debe ser positiva.");
        this.capacidad = capacidad;
    }
    public String getPatente() { return patente; }
    public void setModelo(String modelo) { this.modelo = Validaciones.textoObligatorio(modelo, "modelo"); }
    public String getModelo() { return modelo; }
    public int getCapacidad() { return capacidad; }

    @Override
    public String mostrarResumen() {
        return "Vehículo: " + patente + " | " + modelo + " | Capacidad: " + capacidad;
    }
    @Override
    public String toString() { return mostrarResumen(); }
}
