package model;

import util.Validaciones;

/** Clase base para las personas vinculadas a Llanquihue Tour. */
public class Persona implements Registrable {
    private Rut rut;
    private String pasaporte;
    private String nombre;
    private String apellido;
    private String telefono;
    private String email;
    private Direccion direccion;

    public Persona(String rut, String nombre, String apellido, String telefono, String email, Direccion direccion) {
        setRut(rut); setNombre(nombre); setApellido(apellido); setTelefono(telefono); setEmail(email); setDireccion(direccion);
    }
    public String getRut() { return rut == null ? pasaporte : rut.getValor(); }
    public void setRut(String rut) { String id = Validaciones.textoObligatorio(rut, "RUT/identificador").toUpperCase(java.util.Locale.ROOT);
        if (id.matches("PASSP-[A-Z]{2}-[A-Z0-9]+")) { this.rut = null; pasaporte = id; }
        else { this.rut = new Rut(id); pasaporte = null; } }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = Validaciones.textoObligatorio(nombre, "nombre"); }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = Validaciones.textoObligatorio(apellido, "apellido"); }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = Validaciones.textoObligatorio(telefono, "teléfono"); }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = Validaciones.email(email); }
    public Direccion getDireccion() { return direccion; }
    public void setDireccion(Direccion direccion) {
        if (direccion == null) throw new IllegalArgumentException("La dirección es obligatoria.");
        this.direccion = direccion;
    }
    @Override public String toString() {
        return "Tipo: Persona | Identificador: " + getRut() + " | Nombre: " + nombre + " " + apellido
                + " | Teléfono: " + telefono + " | Email: " + email + " | Dirección: " + direccion;
    }
    @Override
    public String mostrarResumen() {
        return "Persona: " + getNombre() + " " + getApellido() + " | RUT: " + getRut();
    }
}
