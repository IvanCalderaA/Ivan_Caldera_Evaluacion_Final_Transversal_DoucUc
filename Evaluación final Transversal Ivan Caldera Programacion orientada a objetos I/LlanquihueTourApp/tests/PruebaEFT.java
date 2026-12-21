import data.*;
import model.*;
import java.nio.file.Path;
import java.time.LocalDate;
public class PruebaEFT {
    public static void main(String[] args) throws Exception {
        GestorEntidades g = new GestorEntidades();
        new CargadorTxt().cargar(g, Path.of("data"));
        if (g.listar().size()!=20) throw new AssertionError("Carga: "+g.listar().size());
        Reserva r = g.buscar("R01", Reserva.class);
        if (g.disponibles(r.getTour(),r.getFecha())!=10 || r.getTotal()!=50000) throw new AssertionError("Cupos o total");
        try { g.agregar(new Reserva("R02",r.getCliente(),r.getTour(),r.getFecha(),11)); throw new AssertionError("Sobreventa"); } catch (IllegalArgumentException esperado) {}
        try { new Rut("12345678-0"); throw new AssertionError("RUT"); } catch (util.RutInvalidoException esperado) {}
        r.cancelar();
        if (g.disponibles(r.getTour(),r.getFecha())!=12) throw new AssertionError("Cancelación");
        if (!g.resumen("Guía").contains("Experiencia")) throw new AssertionError("Filtro");
        System.out.println("OK: carga, RUT, cupos, total, cancelación y filtro.");
    }
}
