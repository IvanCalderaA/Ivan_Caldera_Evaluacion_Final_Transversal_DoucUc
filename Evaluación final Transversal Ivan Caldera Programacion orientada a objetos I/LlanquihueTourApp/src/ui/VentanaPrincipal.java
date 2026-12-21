package ui;

import data.GestorEntidades;
import model.*;
import javax.swing.*;
import java.awt.*;

/** Formularios Swing para ingresar y visualizar entidades durante la sesión. */
public class VentanaPrincipal extends JFrame {
    private final GestorEntidades gestor;
    private final JTextField busqueda = new JTextField(15);
    private final JTextArea salida = new JTextArea(18, 65);
    private final JComboBox<String> filtro = new JComboBox<>(new String[]{"Todos", "Guía", "Vehículo", "Colaborador", "Cliente", "Empleado", "Persona", "Proveedor", "Tour", "Reserva"});

    public VentanaPrincipal(GestorEntidades gestor) {
        super("Llanquihue Tour - Gestión de entidades");
        this.gestor = gestor;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel botones = new JPanel(new GridLayout(0, 5, 5, 5));
        JButton guia = new JButton("Nuevo guía");
        JButton vehiculo = new JButton("Nuevo vehículo");
        JButton colaborador = new JButton("Nuevo colaborador");
        guia.addActionListener(e -> ingresarPersona(true));
        vehiculo.addActionListener(e -> ingresarVehiculo());
        colaborador.addActionListener(e -> ingresarPersona(false));
        botones.add(guia); botones.add(vehiculo); botones.add(colaborador);
        boton(botones,"Nuevo cliente", () -> ingresarOtro(false));
        boton(botones,"Nuevo proveedor", () -> ingresarOtro(true));
        boton(botones,"Nuevo tour", this::ingresarTour);
        boton(botones,"Nueva reserva", this::ingresarReserva);
        boton(botones,"Cancelar reserva", this::cancelarReserva);
        boton(botones,"Editar itinerario", this::editarTour);
        botones.add(busqueda);
        boton(botones,"Buscar", this::actualizar);
        botones.add(new JLabel("Filtrar:")); botones.add(filtro);
        filtro.addActionListener(e -> actualizar());
        salida.setEditable(false);
        salida.setLineWrap(true);
        salida.setWrapStyleWord(true);
        add(botones, BorderLayout.NORTH);
        add(new JScrollPane(salida), BorderLayout.CENTER);
        add(new JLabel("  Los nuevos registros se mantienen durante esta sesión."), BorderLayout.SOUTH);
        actualizar();
        pack();
        setLocationRelativeTo(null);
    }

    private void actualizar() {
        salida.setText(gestor.resumen((String) filtro.getSelectedItem(), busqueda.getText()));
        salida.setCaretPosition(0);
    }

    private String[] formulario(String titulo, String... etiquetas) {
        JPanel panel = new JPanel(new GridLayout(0, 2, 6, 4));
        JTextField[] campos = new JTextField[etiquetas.length];
        for (int i = 0; i < etiquetas.length; i++) {
            panel.add(new JLabel(etiquetas[i]));
            campos[i] = new JTextField(18);
            panel.add(campos[i]);
        }
        if (JOptionPane.showConfirmDialog(this, panel, titulo, JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return null;
        String[] datos = new String[campos.length];
        for (int i = 0; i < campos.length; i++) datos[i] = campos[i].getText().trim();
        return datos;
    }

    private void ingresarVehiculo() {
        String[] d = formulario("Registrar vehículo", "Patente", "Modelo", "Capacidad (pasajeros)");
        if (d == null) return;
        try {
            guardar(new Vehiculo(d[0], d[1], Integer.parseInt(d[2])));
        } catch (IllegalArgumentException ex) { error(ex); }
    }

    private void ingresarPersona(boolean guia) {
        String[] d = guia ? formulario("Registrar guía", "RUT", "Nombre", "Apellido", "Teléfono", "Email", "Calle", "Número", "Ciudad", "Región", "Salario", "Fecha ingreso", "Idiomas", "Especialidad", "Años experiencia")
                : formulario("Registrar colaborador", "RUT", "Nombre", "Apellido", "Teléfono", "Email", "Calle", "Número", "Ciudad", "Región", "Servicio", "Empresa");
        if (d == null) return;
        try {
            Direccion direccion = new Direccion(d[5], d[6], d[7], d[8]);
            if (guia) {
                guardar(new GuiaTuristico(d[0], d[1], d[2], d[3], d[4], direccion, Double.parseDouble(d[9]), d[10], d[11], d[12], Integer.parseInt(d[13])));
            } else {
                guardar(new ColaboradorExterno(d[0], d[1], d[2], d[3], d[4], direccion, d[9], d[10]));
            }
        } catch (IllegalArgumentException ex) { error(ex); }
    }

    private void guardar(Registrable entidad) {
        gestor.agregar(entidad);
        busqueda.setText("");
        filtro.setSelectedItem("Todos");
        actualizar();
        JOptionPane.showMessageDialog(this, entidad.mostrarResumen(), "Registro agregado", JOptionPane.INFORMATION_MESSAGE);
    }

    private void boton(JPanel panel, String texto, Runnable accion) {
        JButton b = new JButton(texto);
        b.addActionListener(e -> { try { accion.run(); } catch (RuntimeException ex) { JOptionPane.showMessageDialog(this, ex.getMessage(), "Datos incorrectos", JOptionPane.ERROR_MESSAGE); } });
        panel.add(b);
    }
    private <T extends Registrable> T elegir(String id, Class<T> clase) {
        T entidad = gestor.buscar(id, clase);
        if (entidad == null) throw new IllegalArgumentException("No existe " + clase.getSimpleName() + ": " + id);
        return entidad;
    }
    private void ingresarOtro(boolean proveedor) {
        String[] d = formulario(proveedor ? "Proveedor" : "Cliente", "RUT o pasaporte", "Nombre", "Apellido", "Teléfono", "Email", "Calle", "Número", "Ciudad", "Región", proveedor ? "Servicio" : "Nacionalidad", proveedor ? "Empresa" : "Nacional/Internacional");
        if (d == null) return;
        Direccion dir = new Direccion(d[5],d[6],d[7],d[8]);
        guardar(proveedor ? new Proveedor(d[0],d[1],d[2],d[3],d[4],dir,d[9],d[10]) : new Cliente(d[0],d[1],d[2],d[3],d[4],dir,d[9],d[10]));
    }
    private void ingresarTour() {
        String[] d = formulario("Nuevo tour", "Código", "Nombre", "Itinerario y horarios", "RUT guía", "RUT proveedor", "Precio por persona", "Cupos");
        if (d != null) guardar(new Tour(d[0],d[1],d[2],elegir(d[3],GuiaTuristico.class),elegir(d[4],Proveedor.class),Integer.parseInt(d[5]),Integer.parseInt(d[6])));
    }
    private void ingresarReserva() {
        String[] d = formulario("Nueva reserva", "Código", "RUT o pasaporte cliente", "Código tour", "Fecha AAAA-MM-DD", "Pasajeros");
        if (d != null) guardar(new Reserva(d[0],elegir(d[1],Cliente.class),elegir(d[2],Tour.class),java.time.LocalDate.parse(d[3]),Integer.parseInt(d[4])));
    }
    private void cancelarReserva() {
        String[] d = formulario("Cancelar reserva", "Código reserva");
        if (d != null) { elegir(d[0],Reserva.class).cancelar(); actualizar(); }
    }
    private void editarTour() {
        String[] d = formulario("Editar itinerario", "Código tour", "Nuevo itinerario y horarios");
        if (d != null) { elegir(d[0],Tour.class).setItinerario(d[1]); actualizar(); }
    }
    private void error(IllegalArgumentException ex) {
        String mensaje = ex instanceof NumberFormatException ? "Ingresa valores numéricos válidos." : ex.getMessage();
        JOptionPane.showMessageDialog(this, mensaje, "Datos incorrectos", JOptionPane.ERROR_MESSAGE);
    }
}
