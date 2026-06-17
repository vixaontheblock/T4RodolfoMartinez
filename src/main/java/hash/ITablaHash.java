package hash;

import model.Contacto;

/**
 * Interfaz de la tabla hash.
 */
public interface ITablaHash {

    boolean insertar(Contacto contacto, String tipoHash);

    Contacto buscar(String telefono, String tipoHash);

    boolean eliminar(String telefono, String tipoHash);

    Contacto[] obtenerTodos();

    int getTamano();

    int getOcupados();

    int getColisiones();
}
