package model;
import util.Validaciones;
/** Paquete turístico compuesto por un guía y un proveedor. */
public class Tour implements Registrable {
    private final String codigo;
    private String nombre, itinerario;
    private final GuiaTuristico guia;
    private final Proveedor proveedor;
    private final int precio, cupos;
    public Tour(String codigo, String nombre, String itinerario, GuiaTuristico guia, Proveedor proveedor, int precio, int cupos) {
        this.codigo = Validaciones.textoObligatorio(codigo,"código").toUpperCase(java.util.Locale.ROOT);
        setNombre(nombre); setItinerario(itinerario);
        this.guia = java.util.Objects.requireNonNull(guia);
        this.proveedor = java.util.Objects.requireNonNull(proveedor);
        if (precio <= 0 || cupos <= 0) throw new IllegalArgumentException("Precio y cupos deben ser positivos.");
        this.precio = precio; this.cupos = cupos;
    }
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = Validaciones.textoObligatorio(nombre,"nombre"); }
    public String getItinerario() { return itinerario; }
    public void setItinerario(String itinerario) { this.itinerario = Validaciones.textoObligatorio(itinerario,"itinerario"); }
    public GuiaTuristico getGuia() { return guia; }
    public Proveedor getProveedor() { return proveedor; }
    public int getPrecio() { return precio; }
    public int getCupos() { return cupos; }
    @Override public String mostrarResumen() { return codigo + " | " + nombre + " | $" + precio + " por persona | Cupos: " + cupos + " | Guía: " + guia.getNombre() + " | Proveedor: " + proveedor.getEmpresa() + "\n  Itinerario: " + itinerario; }
    @Override public String toString() { return mostrarResumen(); }
}
