package model;

/**
 * Modelo temporal para pruebas
 * de interfaz.
 *
 * Luego será reemplazado
 * por Contacto.java.
 */
public class ContactoMock {

    private String telefono;
    private String nombre;
    private String correo;

    /**
     * Constructor.
     */
    public ContactoMock(
            String telefono,
            String nombre,
            String correo
    ) {
        this.telefono = telefono;
        this.nombre = nombre;
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }
}