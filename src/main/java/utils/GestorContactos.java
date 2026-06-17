package utils;

import hash.TablaHash;
import model.Contacto;

/**
 * Puente entre la lógica de hash y la interfaz gráfica.
 * Recibe la tabla hash y el tipo de hash seleccionado por el usuario.
 */
public class GestorContactos {

    public static class ResultadoOperacion {
        public final boolean exitoso;
        public final String  mensaje;
        public final Contacto contacto;

        public ResultadoOperacion(boolean exitoso, String mensaje, Contacto contacto) {
            this.exitoso   = exitoso;
            this.mensaje   = mensaje;
            this.contacto  = contacto;
        }

        public ResultadoOperacion(boolean exitoso, String mensaje) {
            this(exitoso, mensaje, null);
        }
    }

    private final TablaHash tabla;
    private String tipoHash; // "Residuo" | "Cuadrado Medio" | "Pliegue"

    public GestorContactos(TablaHash tabla) {
        if (tabla == null) throw new IllegalArgumentException("La tabla hash no puede ser null.");
        this.tabla    = tabla;
        this.tipoHash = "Residuo"; // valor por defecto
    }

    /** Permite cambiar el tipo de hash desde la UI. */
    public void setTipoHash(String tipoHash) {
        this.tipoHash = tipoHash;
    }

    public String getTipoHash() { return tipoHash; }

    // ── Operaciones ────────────────────────────────────────────────────────────

    public ResultadoOperacion insertar(String telefono, String nombre, String correo) {

        if (telefono == null || telefono.trim().isEmpty())
            return new ResultadoOperacion(false, "El teléfono no puede estar vacío.");
        if (nombre == null || nombre.trim().isEmpty())
            return new ResultadoOperacion(false, "El nombre no puede estar vacío.");
        if (correo == null || correo.trim().isEmpty())
            return new ResultadoOperacion(false, "El correo no puede estar vacío.");

        String telLimpio = telefono.trim().replaceAll("[\\s\\-()]", "");
        if (!telLimpio.matches("\\d+"))
            return new ResultadoOperacion(false,
                "El teléfono solo debe contener dígitos (se permiten espacios, guiones y paréntesis).");

        if (existeDuplicado(telLimpio))
            return new ResultadoOperacion(false,
                "LLAVE DUPLICADA: El teléfono " + telLimpio + " ya está registrado.");

        Contacto nuevo = new Contacto(telLimpio, nombre, correo);
        boolean ok = tabla.insertar(nuevo, tipoHash);

        if (ok)
            return new ResultadoOperacion(true,
                "Contacto insertado correctamente: " + telLimpio, nuevo);
        else
            return new ResultadoOperacion(false,
                "No se pudo insertar. La tabla hash está llena.");
    }

    public ResultadoOperacion buscar(String telefono) {
        if (telefono == null || telefono.trim().isEmpty())
            return new ResultadoOperacion(false, "Ingrese un teléfono para buscar.");

        String telLimpio  = telefono.trim().replaceAll("[\\s\\-()]", "");
        Contacto encontrado = tabla.buscar(telLimpio, tipoHash);

        if (encontrado != null)
            return new ResultadoOperacion(true,
                "Contacto encontrado: " + encontrado.getNombre(), encontrado);
        else
            return new ResultadoOperacion(false,
                "No se encontró ningún contacto con el teléfono: " + telLimpio);
    }

    public ResultadoOperacion eliminar(String telefono) {
        if (telefono == null || telefono.trim().isEmpty())
            return new ResultadoOperacion(false, "Ingrese un teléfono para eliminar.");

        String telLimpio = telefono.trim().replaceAll("[\\s\\-()]", "");

        Contacto existente = tabla.buscar(telLimpio, tipoHash);
        if (existente == null)
            return new ResultadoOperacion(false,
                "No existe un contacto con el teléfono: " + telLimpio);

        boolean ok = tabla.eliminar(telLimpio, tipoHash);

        if (ok)
            return new ResultadoOperacion(true,
                "Contacto eliminado: " + existente.getNombre() + " (" + telLimpio + ")",
                existente);
        else
            return new ResultadoOperacion(false,
                "Error al eliminar el contacto con teléfono: " + telLimpio);
    }

    public boolean existeDuplicado(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) return false;
        return tabla.buscar(telefono.trim(), tipoHash) != null;
    }

    public TablaHash getTabla() { return tabla; }
}
