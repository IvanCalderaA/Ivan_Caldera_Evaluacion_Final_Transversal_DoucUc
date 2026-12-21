package util;
/** Error específico de validación del RUT. */
public class RutInvalidoException extends IllegalArgumentException {
    public RutInvalidoException(String mensaje) { super(mensaje); }
}
