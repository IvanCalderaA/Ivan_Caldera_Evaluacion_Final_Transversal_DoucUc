package model;
import util.RutInvalidoException;
/** Identificador chileno validado mediante módulo 11. */
public final class Rut {
    private final String valor;
    public Rut(String texto) {
        String r = texto == null ? "" : texto.replace(".", "").trim().toUpperCase(java.util.Locale.ROOT);
        if (!r.matches("[1-9][0-9]{6,7}-[0-9K]")) throw new RutInvalidoException("Formato de RUT inválido.");
        String cuerpo = r.split("-")[0];
        int suma = 0, factor = 2;
        for (int i = cuerpo.length()-1; i >= 0; i--) {
            suma += (cuerpo.charAt(i)-'0') * factor;
            factor = factor == 7 ? 2 : factor+1;
        }
        int dv = 11-suma%11;
        String esperado = dv == 11 ? "0" : dv == 10 ? "K" : String.valueOf(dv);
        if (!r.endsWith("-"+esperado)) throw new RutInvalidoException("Dígito verificador incorrecto: " + texto);
        valor = r;
    }
    public String getValor() { return valor; }
    @Override public String toString() { return valor; }
}
