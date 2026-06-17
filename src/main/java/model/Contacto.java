package model;

/**
 * clase que representa un contacto en el directorio telefonico.
 * contiene: telefono (llave), nombre y correo.
 */
public class Contacto {

    private String telefono; // llave primaria para identificar el contacto
    private String nombre; // nombre del contacto
    private String correo; // correo electronico del contacto

    // ─── Constructores ──────────────────────────────────────────────────────────

    /**
     * constructor que crea un contacto con telefono, nombre y correo.
     * usa trim() para quitar espacios al inicio y final de cada dato.
     */
    public Contacto(String telefono, String nombre, String correo) {
        this.telefono = telefono.trim();
        this.nombre   = nombre.trim();
        this.correo   = correo.trim();
    }

    /**
     * constructor de copia. crea un nuevo contacto copiando los datos de otro.
     */
    public Contacto(Contacto otro) {
        this.telefono = otro.telefono;
        this.nombre   = otro.nombre;
        this.correo   = otro.correo;
    }

    // ─── Getters y Setters ───────────────────────────────────────────────────────

    /**
     * devuelve el telefono del contacto.
     */
    public String getTelefono() { return telefono; }

    /**
     * actualiza el telefono del contacto quitando espacios extra.
     */
    public void setTelefono(String telefono) { this.telefono = telefono.trim(); }

    /**
     * devuelve el nombre del contacto.
     */
    public String getNombre() { return nombre; }

    /**
     * actualiza el nombre del contacto quitando espacios extra.
     */
    public void setNombre(String nombre) { this.nombre = nombre.trim(); }

    /**
     * devuelve el correo del contacto.
     */
    public String getCorreo() { return correo; }

    /**
     * actualiza el correo del contacto quitando espacios extra.
     */
    public void setCorreo(String correo) { this.correo = correo.trim(); }

    // ─── Utilidades ──────────────────────────────────────────────────────────────

    /**
     * valida que el contacto tenga al menos telefono y nombre.
     * retorna true si ambos existen y no estan vacios.
     */
    public boolean esValido() {
        return telefono != null && !telefono.isEmpty()
            && nombre   != null && !nombre.isEmpty();
    }

    /**
     * convierte el contacto a texto mostrando todos sus datos.
     */
    @Override
    public String toString() {
        return "Contacto{telefono='" + telefono
             + "', nombre='" + nombre
             + "', correo='" + correo + "'}";
    }

    /**
     * compara si dos contactos son iguales basandose solo en el telefono.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Contacto)) return false;
        Contacto otro = (Contacto) obj;
        return telefono.equals(otro.telefono);
    }

    /**
     * genera un codigo unico basado en el telefono para usar en estructuras como hashmap.
     */
    @Override
    public int hashCode() {
        return telefono.hashCode();
    }
}