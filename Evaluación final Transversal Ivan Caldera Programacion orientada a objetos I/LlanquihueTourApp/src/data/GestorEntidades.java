package data;

import model.*;
import java.util.ArrayList;
import java.util.List;

/** Colección polimórfica compartida por todos los formularios. */
public class GestorEntidades {
    private final ArrayList<Registrable> entidades = new ArrayList<>();

    public void agregar(Registrable entidad) {
        if (entidad == null) throw new IllegalArgumentException("Entidad obligatoria.");
        for (Registrable existente : entidades) {
            if (entidad instanceof Persona && existente instanceof Persona &&
                ((Persona) entidad).getRut().equalsIgnoreCase(((Persona) existente).getRut())) {
                throw new IllegalArgumentException("Identificador duplicado.");
            }
            if (entidad instanceof Vehiculo && existente instanceof Vehiculo &&
                ((Vehiculo) entidad).getPatente().equalsIgnoreCase(((Vehiculo) existente).getPatente())) {
                throw new IllegalArgumentException("Patente duplicada.");
            }
        }
        if (entidad instanceof Tour && buscar(((Tour) entidad).getCodigo(), Tour.class) != null) throw new IllegalArgumentException("Tour duplicado.");
        if (entidad instanceof Reserva) {
            Reserva r = (Reserva) entidad;
            if (buscar(r.getCodigo(), Reserva.class) != null) throw new IllegalArgumentException("Reserva duplicada.");
            if (r.getPasajeros() > disponibles(r.getTour(), r.getFecha())) throw new IllegalArgumentException("Cupos insuficientes.");
            r.getCliente().registrarReserva();
        }
        entidades.add(entidad);
    }

    public List<Registrable> listar() { return new ArrayList<>(entidades); }

    public String tipo(Registrable entidad) {
        if (entidad instanceof Tour) return "Tour";
        if (entidad instanceof Reserva) return "Reserva";
        if (entidad instanceof Proveedor) return "Proveedor";
        if (entidad instanceof GuiaTuristico) return "Guía";
        if (entidad instanceof Vehiculo) return "Vehículo";
        if (entidad instanceof ColaboradorExterno) return "Colaborador";
        if (entidad instanceof Cliente) return "Cliente";
        if (entidad instanceof Empleado) return "Empleado";
        return "Persona";
    }

    public int disponibles(Tour tour, java.time.LocalDate fecha) {
        int libres = tour.getCupos();
        for (Registrable e : entidades) if (e instanceof Reserva) {
            Reserva r = (Reserva)e;
            if (!r.isCancelada() && r.getTour() == tour && r.getFecha().equals(fecha)) libres -= r.getPasajeros();
        }
        return libres;
    }
    public <T extends Registrable> T buscar(String id, Class<T> clase) {
        String clave = id.replace(".", "").trim();
        for (Registrable e : entidades) {
            String codigo = e instanceof Persona ? ((Persona)e).getRut() : e instanceof Tour ? ((Tour)e).getCodigo() : e instanceof Reserva ? ((Reserva)e).getCodigo() : e instanceof Vehiculo ? ((Vehiculo)e).getPatente() : "";
            if (clase.isInstance(e) && codigo.equalsIgnoreCase(clave)) return clase.cast(e);
        }
        return null;
    }
    public String resumen(String filtro) { return resumen(filtro, ""); }
    public String resumen(String filtro, String busqueda) {
        StringBuilder salida = new StringBuilder();
        int cantidad = 0;
        for (Registrable entidad : entidades) {
            if (!filtro.equals("Todos") && !tipo(entidad).equals(filtro)) continue;
            if (!(entidad.toString()+" "+entidad.mostrarResumen()).toLowerCase(java.util.Locale.ROOT).contains(busqueda.toLowerCase(java.util.Locale.ROOT))) continue;
            cantidad++;
            // Despacho polimórfico: cada clase produce su propio resumen.
            salida.append(entidad.mostrarResumen()).append('\n');
            if (entidad instanceof Persona) salida.append("  ID: ").append(((Persona) entidad).getRut()).append('\n');
            // instanceof permite aplicar acciones específicas a cada tipo.
            if (entidad instanceof GuiaTuristico) {
                GuiaTuristico guia = (GuiaTuristico) entidad;
                salida.append("  Experiencia: ").append(guia.getAniosExperiencia()).append(" años\n");
            } else if (entidad instanceof Vehiculo) {
                Vehiculo vehiculo = (Vehiculo) entidad;
                salida.append("  Transporte: ").append(vehiculo.getCapacidad() >= 10 ? "grupos grandes" : "grupos pequeños").append('\n');
            } else if (entidad instanceof ColaboradorExterno) {
                ColaboradorExterno colaborador = (ColaboradorExterno) entidad;
                salida.append("  Coordinar servicio externo: ").append(colaborador.getServicio()).append('\n');
            }
            salida.append('\n');
        }
        return "Registros: " + cantidad + "\n\n" + salida;
    }
}
