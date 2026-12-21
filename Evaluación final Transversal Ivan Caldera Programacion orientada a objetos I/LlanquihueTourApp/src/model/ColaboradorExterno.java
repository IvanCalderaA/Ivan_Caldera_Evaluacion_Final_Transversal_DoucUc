package model;

import util.Validaciones;

/** Tercera subclase directa de Persona, junto a Cliente y Empleado. */
public class ColaboradorExterno extends Persona {
    private String servicio;
    private String empresa;

    public ColaboradorExterno(String rut, String nombre, String apellido, String telefono,
                              String email, Direccion direccion, String servicio, String empresa) {
        super(rut, nombre, apellido, telefono, email, direccion);
        setServicio(servicio);
        setEmpresa(empresa);
    }
    public void setServicio(String servicio) { this.servicio = Validaciones.textoObligatorio(servicio, "servicio"); }
    public void setEmpresa(String empresa) { this.empresa = Validaciones.textoObligatorio(empresa, "empresa"); }
    public String getServicio() { return servicio; }
    public String getEmpresa() { return empresa; }
    @Override
    public String mostrarResumen() {
        return "Colaborador: " + getNombre() + " " + getApellido() + " | " + empresa + " | " + servicio;
    }
    @Override
    public String toString() { return mostrarResumen() + " | " + super.toString(); }
}
