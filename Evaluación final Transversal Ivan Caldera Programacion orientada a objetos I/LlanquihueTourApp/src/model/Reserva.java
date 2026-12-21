package model;
import java.time.LocalDate;
import util.Validaciones;
/** Reserva asociada a un cliente y a un tour en una fecha determinada. */
public class Reserva implements Registrable {
    private final String codigo;
    private final Cliente cliente;
    private final Tour tour;
    private final LocalDate fecha;
    private final int pasajeros;
    private boolean cancelada;
    public Reserva(String codigo, Cliente cliente, Tour tour, LocalDate fecha, int pasajeros) {
        this.codigo = Validaciones.textoObligatorio(codigo,"código").toUpperCase(java.util.Locale.ROOT);
        this.cliente = java.util.Objects.requireNonNull(cliente);
        this.tour = java.util.Objects.requireNonNull(tour);
        this.fecha = java.util.Objects.requireNonNull(fecha);
        if (pasajeros <= 0) throw new IllegalArgumentException("Pasajeros debe ser positivo.");
        this.pasajeros = pasajeros;
    }
    public String getCodigo() { return codigo; }
    public Cliente getCliente() { return cliente; }
    public Tour getTour() { return tour; }
    public LocalDate getFecha() { return fecha; }
    public int getPasajeros() { return pasajeros; }
    public boolean isCancelada() { return cancelada; }
    public void cancelar() { if (cancelada) throw new IllegalArgumentException("Reserva ya cancelada."); cancelada = true; }
    public long getTotal() { return (long) pasajeros * tour.getPrecio(); }
    @Override public String mostrarResumen() { return codigo + " | " + cliente.getNombre() + " | " + tour.getNombre() + " | " + fecha + " | Pasajeros: " + pasajeros + " | Total: $" + getTotal() + " | " + (cancelada ? "Cancelada" : "Confirmada"); }
    @Override public String toString() { return mostrarResumen(); }
}
