package utils;
import model.Contacto;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
// importa set como interfaz para manejar el conjunto de telefonos unicos

/**
 * lee un archivo txt con contactos y los carga en la tabla hash.
 * detecta y reporta llaves duplicadas dentro del archivo y contra la tabla.
 * formato esperado: telefono,nombre,correo por linea.
 * ignora lineas vacias o que comienzan con '#'.
 */
public class LectorTXT {

    // clase interna que guarda las estadisticas y detalles de la carga del archivo
    public static class ResultadoCarga {
        public final int    totalLeidas; // cantidad total de lineas procesadas (sin contar comentarios/vacias)
        public final int    insertadas; // cantidad de contactos agregados exitosamente a la tabla
        public final int    duplicadasEnArchivo; // telefonos repetidos dentro del mismo txt
        public final int    duplicadasEnTabla; // telefonos que ya existian en la tabla hash antes de cargar
        public final int    erroresFormato; // lineas que no tenian el formato correcto de 3 campos
        public final List<String> mensajes; // lista detallada de lo que paso con cada linea (exito, error, dup)

        /**
         * constructor que inicializa todas las estadisticas de la carga.
         */
        public ResultadoCarga(int totalLeidas, int insertadas,
                              int dupArchivo, int dupTabla,
                              int errores, List<String> mensajes) {
            this.totalLeidas         = totalLeidas;
            this.insertadas          = insertadas;
            this.duplicadasEnArchivo = dupArchivo;
            this.duplicadasEnTabla   = dupTabla;
            this.erroresFormato      = errores;
            this.mensajes            = mensajes;
        }

        /**
         * convierte las estadisticas a un texto legible para mostrar al usuario.
         */
        @Override
        public String toString() {
            return String.format(
                "Carga finalizada:\n" +
                "  Líneas leídas       : %d\n"  +
                "  Insertadas          : %d\n"  +
                "  Dup. en archivo     : %d\n"  +
                "  Dup. en tabla       : %d\n"  +
                "  Errores de formato  : %d",
                totalLeidas, insertadas,
                duplicadasEnArchivo, duplicadasEnTabla, erroresFormato
            );
        }
    }

    // ─── Método principal de carga ───────────────────────────────────────────────

    /**
     * lee el archivo indicado y carga los contactos en el gestor.
     * usa un conjunto (hashset) para recordar telefonos ya vistos en el archivo y evitar duplicados internos.
     */
    public static ResultadoCarga cargar(String rutaArchivo, GestorContactos gestor)
            throws IOException {

        List<String> mensajes = new ArrayList<>(); // lista para guardar el historial de operaciones
        Set<String>  teléfonosEnArchivo = new HashSet<>(); // conjunto para detectar dups dentro del txt

        int totalLeidas         = 0; // contador de lineas validas leidas
        int insertadas          = 0; // contador de inserciones exitosas
        int duplicadasEnArchivo = 0; // contador de duplicados encontrados en el propio archivo
        int duplicadasEnTabla   = 0; // contador de duplicados contra la base de datos existente
        int erroresFormato      = 0; // contador de lineas mal formateadas

        // abre el archivo para lectura usando try-with-resources para cerrar automaticamente al terminar
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            int numeroLinea = 0;

            // lee el archivo linea por linea hasta que no queden mas
            while ((linea = br.readLine()) != null) {
                numeroLinea++;
                linea = linea.trim(); // quita espacios al inicio y final de la linea

                // ignorar líneas vacías y comentarios que empiezan con #
                if (linea.isEmpty() || linea.startsWith("#")) continue;

                totalLeidas++;

                // separar los campos usando la coma como delimitador. -1 mantiene campos vacios al final si los hay
                String[] partes = linea.split(",", -1);
                
                // verificar que haya al menos 3 campos (telefono, nombre, correo)
                if (partes.length < 3) {
                    erroresFormato++;
                    mensajes.add("[Línea " + numeroLinea + "] ERROR de formato: '" + linea
                               + "' (se esperan 3 campos: telefono,nombre,correo)");
                    continue; // salta a la siguiente linea sin procesar esta
                }

                // extrae y limpia cada campo individualmente
                String telefono = partes[0].trim();
                String nombre   = partes[1].trim();
                String correo   = partes[2].trim();

                // normaliza el teléfono quitando espacios, guiones y parentesis para comparar correctamente
                String telNorm = telefono.replaceAll("[\\s\\-()]", "");

                // ── Detectar duplicado DENTRO del mismo archivo ──────────────────
                // verifica si este telefono ya fue visto en una linea anterior del mismo archivo
                if (teléfonosEnArchivo.contains(telNorm)) {
                    duplicadasEnArchivo++;
                    mensajes.add("[Línea " + numeroLinea + "] DUPLICADO EN ARCHIVO: teléfono "
                               + telNorm + " ya apareció antes en este TXT.");
                    continue; // salta la insercion porque ya esta en la lista temporal
                }
                teléfonosEnArchivo.add(telNorm); // agrega el telefono a la lista de vistos

                // ── Insertar a través del gestor (detecta dup en tabla también) ──
                // llama al gestor para intentar guardar el contacto en la tabla hash real
                GestorContactos.ResultadoOperacion res =
                    gestor.insertar(telefono, nombre, correo);

                if (res.exitoso) {
                    insertadas++;
                    mensajes.add("[Línea " + numeroLinea + "] OK: " + res.mensaje);
                } else {
                    // distinguir si es duplicado en tabla o error distinto
                    if (res.mensaje.startsWith("LLAVE DUPLICADA")) {
                        duplicadasEnTabla++;
                    }
                    mensajes.add("[Línea " + numeroLinea + "] FALLO: " + res.mensaje);
                }
            }
        }

        // retorna el objeto con todas las estadisticas recopiladas durante el proceso
        return new ResultadoCarga(totalLeidas, insertadas,
                                  duplicadasEnArchivo, duplicadasEnTabla,
                                  erroresFormato, mensajes);
    }
}