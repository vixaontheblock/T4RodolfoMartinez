package hash;

import model.Contacto;

/**
 * Implementación de tabla hash con sondeo lineal.
 * Soporta tres métodos de hash: residuo, cuadrado medio y pliegue.
 */
public class TablaHash implements ITablaHash {

    private Contacto[] tabla;
    private int tamaño;
    private int elementos;
    private int colisiones;

    // Marcador de celda eliminada (para sondeo lineal correcto)
    private static final Contacto ELIMINADO = new Contacto("__ELIMINADO__", "", "");

    public TablaHash(int tamaño) {
        this.tamaño    = tamaño;
        this.tabla     = new Contacto[tamaño];
        this.elementos = 0;
        this.colisiones = 0;
    }

    // ── Funciones hash ────────────────────────────────────────────────────────

    public int hashResiduo(int clave) {
        return Math.abs(clave % tamaño);
    }

    public int hashCuadradoMedio(int clave) {
        long cuadrado = (long) clave * clave;
        String str    = String.valueOf(Math.abs(cuadrado));
        int inicio    = Math.max(0, str.length() / 2 - 1);
        int fin       = Math.min(str.length(), inicio + 2);
        int resultado = Integer.parseInt(str.substring(inicio, fin));
        return resultado % tamaño;
    }

    public int hashPliegue(int clave) {
        String claveStr = String.valueOf(Math.abs(clave));
        int suma = 0;
        for (int i = 0; i < claveStr.length(); i += 2) {
            int fin = Math.min(i + 2, claveStr.length());
            suma += Integer.parseInt(claveStr.substring(i, fin));
        }
        return suma % tamaño;
    }

    // ── Sondeo lineal ─────────────────────────────────────────────────────────

    private int rehashLineal(int indiceOriginal) {
        int indice = (indiceOriginal + 1) % tamaño;
        while (tabla[indice] != null && tabla[indice] != ELIMINADO) {
            colisiones++;
            indice = (indice + 1) % tamaño;
            if (indice == indiceOriginal) return -1; // tabla llena
        }
        return indice;
    }

    // ── Operaciones principales ───────────────────────────────────────────────

    @Override
    public boolean insertar(Contacto contacto, String tipoHash) {
        if (elementos >= tamaño) return false;

        int clave  = parseTelefono(contacto.getTelefono());
        int indice = obtenerIndice(clave, tipoHash);

        if (tabla[indice] != null && tabla[indice] != ELIMINADO) {
            colisiones++;
            indice = rehashLineal(indice);
            if (indice == -1) return false;
        }

        tabla[indice] = contacto;
        elementos++;
        return true;
    }

    @Override
    public Contacto buscar(String telefono, String tipoHash) {
        int clave  = parseTelefono(telefono);
        int inicio = obtenerIndice(clave, tipoHash);
        int indice = inicio;

        do {
            if (tabla[indice] == null) return null;
            if (tabla[indice] != ELIMINADO
                    && tabla[indice].getTelefono().equals(telefono)) {
                return tabla[indice];
            }
            indice = (indice + 1) % tamaño;
        } while (indice != inicio);

        return null;
    }

    @Override
    public boolean eliminar(String telefono, String tipoHash) {
        int clave  = parseTelefono(telefono);
        int inicio = obtenerIndice(clave, tipoHash);
        int indice = inicio;

        do {
            if (tabla[indice] == null) return false;
            if (tabla[indice] != ELIMINADO
                    && tabla[indice].getTelefono().equals(telefono)) {
                tabla[indice] = ELIMINADO;
                elementos--;
                return true;
            }
            indice = (indice + 1) % tamaño;
        } while (indice != inicio);

        return false;
    }

    // ── Métodos auxiliares ────────────────────────────────────────────────────

    private int obtenerIndice(int clave, String tipoHash) {
        if (tipoHash == null) return hashResiduo(clave);
        switch (tipoHash.toLowerCase()) {
            case "residuo":        return hashResiduo(clave);
            case "cuadrado medio": return hashCuadradoMedio(clave);
            case "pliegue":        return hashPliegue(clave);
            default:               return hashResiduo(clave);
        }
    }

    /** Convierte el string de teléfono a int de forma segura. */
    private int parseTelefono(String tel) {
        try {
            String limpio = tel.replaceAll("[\\s\\-()]", "");
            // Si es muy largo para int, usar solo los últimos 9 dígitos
            if (limpio.length() > 9) limpio = limpio.substring(limpio.length() - 9);
            return Integer.parseInt(limpio);
        } catch (NumberFormatException e) {
            return Math.abs(tel.hashCode());
        }
    }

    @Override
    public Contacto[] obtenerTodos() {
        return tabla.clone();
    }

    @Override
    public int getTamano() { return tamaño; }

    @Override
    public int getOcupados() { return elementos; }

    public double porcentajeOcupacion() {
        return (elementos * 100.0) / tamaño;
    }

    @Override
    public int getColisiones() { return colisiones; }
}
