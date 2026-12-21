package model;
/** Proveedor de transporte, alojamiento u otros servicios. */
public class Proveedor extends ColaboradorExterno {
    public Proveedor(String rut, String nombre, String apellido, String telefono, String email,
                     Direccion direccion, String servicio, String empresa) {
        super(rut, nombre, apellido, telefono, email, direccion, servicio, empresa);
    }
    @Override public String mostrarResumen() {
        return "Proveedor: " + getEmpresa() + " | " + getServicio() + " | Contacto: " + getNombre();
    }
}
