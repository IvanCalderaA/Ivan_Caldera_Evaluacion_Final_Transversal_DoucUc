# Llanquihue Tour — Evaluación Final Transversal
Autor: Iván Caldera | Desarrollo Orientado a Objetos I | Duoc UC

Prototipo Java Swing para administrar personas, proveedores, vehículos, tours e itinerarios y reservas. Evolución de Semana 8. Los datos iniciales se leen de TXT UTF-8 separados por punto y coma; los cambios son de sesión, no se guardan en disco.

## Ejecutar
Clonar desde la URL de tu repositorio GitHub (pendiente de publicar) con `git clone URL_DEL_REPOSITORIO`. Abrir la carpeta en IntelliJ IDEA, configurar JDK 21 (compatible con Java 11), marcar `src` como Sources Root y ejecutar `app.Main` con directorio de trabajo en la raíz del proyecto. No requiere librerías externas.

## Paquetes
- `model`: Persona, Cliente, Empleado, GuiaTuristico, ColaboradorExterno, Proveedor, Direccion, Rut, Vehiculo, Tour, Reserva e interfaz Registrable.
- `data`: GestorEntidades administra la colección polimórfica, búsqueda, filtros, duplicados y cupos; CargadorTxt carga relaciones entre archivos.
- `service`: RegistroPersonasService convierte líneas TXT en personas.
- `util`: Validaciones y RutInvalidoException (módulo 11).
- `ui`: VentanaPrincipal, formularios Swing.
- `app`: Main, punto de entrada.

## Demostración
Buscar T01; crear reserva R02 con cliente 18901234-9, tour T01, fecha 2027-01-15 y 3 pasajeros. Total $75000. Intentar R03 con 8 pasajeros en misma fecha: debe rechazar por cupos. Cancelar R02 libera 3 cupos. Editar itinerario T01. Filtrar Guía o Proveedor. Los pasaportes de ejemplo conservan formato PASSP-XX-identificador. Los RUT ficticios anteriores se corrigieron por módulo 11.

## Pruebas
En terminal Bash desde raíz: `javac --release 11 -encoding UTF-8 -d out $(find src tests -name '*.java')` y `java -cp out PruebaEFT`. En IntelliJ también puedes marcar tests como Test Sources Root y ejecutar PruebaEFT.
