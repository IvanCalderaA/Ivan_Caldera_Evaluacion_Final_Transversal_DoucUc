package data;
import model.*;
import service.RegistroPersonasService;
import java.nio.file.*;
import java.io.*;
import java.time.LocalDate;
import java.util.*;
/** Carga primero personas, luego tours y finalmente reservas para resolver sus relaciones. */
public class CargadorTxt {
    public void cargar(GestorEntidades gestor, Path carpeta) throws IOException {
        RegistroPersonasService personas = new RegistroPersonasService();
        personas.cargarDesdeTxt(carpeta.resolve("personas.txt").toString());
        for (Persona persona : personas.listarTodos()) gestor.agregar(persona);
        leer(carpeta.resolve("tours.txt"), d -> gestor.agregar(new Tour(d[0],d[1],d[2], gestor.buscar(d[3],GuiaTuristico.class),gestor.buscar(d[4],Proveedor.class),Integer.parseInt(d[5]),Integer.parseInt(d[6]))));
        leer(carpeta.resolve("reservas.txt"), d -> gestor.agregar(new Reserva(d[0],gestor.buscar(d[1],Cliente.class),gestor.buscar(d[2],Tour.class),LocalDate.parse(d[3]),Integer.parseInt(d[4]))));
    }
    private void leer(Path ruta, java.util.function.Consumer<String[]> accion) throws IOException {
        try (BufferedReader lector = Files.newBufferedReader(ruta)) {
            String linea; int numero = 0;
            while ((linea = lector.readLine()) != null) {
                numero++;
                if (linea.isBlank() || linea.startsWith("#")) continue;
                try { accion.accept(linea.split(";",-1)); }
                catch (RuntimeException ex) { throw new IOException(ruta + ": línea " + numero + ": " + ex.getMessage(),ex); }
            }
        }
    }
}
