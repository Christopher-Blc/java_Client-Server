import java.util.ArrayList;
import java.util.Arrays;

/* 
Classe Protocolo

aqui se definen las reglas de comunicacion entre el cliente y el servidor, 

ejemplos:
Peticion: 1.0|SORT|mon hola ahir
Respuesta: OK|1.0|ahir hola mon
*/
public class Protocolo {

    // lista con las versiones de nuestro programa
    private static final ArrayList<String> versiones = new ArrayList<>(Arrays.asList("1.0"));

    public static final String ok = "OK";
    public static final String error = "ERROR";

    // Comandos soportados
    public static final String sort = "SORT";
    public static final String quit = "QUIT";

    // verifica si se soporta la version
    public static boolean versionSoportada(String version) {
        return versiones.contains(version);
    }

    public static boolean esPeticionValida(String linea) {

        if (linea == null) {
            return false;
        }

        String[] partes = linea.split("\\|", -1);

        if (partes.length != 3) {
            return false;
        }

        String version = partes[0].trim();
        String comando = partes[1].trim();
        String cadenas = partes[2].trim();

        // versión obligatoria y soportada
        if (version.isEmpty() || !versionSoportada(version)) {
            return false;
        }

        // comando obligatorio
        if (comando.isEmpty()) {
            return false;
        }

        // comando válido (solo SORT o QUIT)
        if (!(comando.equals(sort)) && !(comando.equals(quit))) {
            return false;
        }

        // SORT necesita cadenas
        if (comando.equals(sort) && cadenas.isEmpty()) {
            return false;
        }

        // QUIT NO necesita cadenas
        return true;
    }

    // mensaje ok
    public static String respuestaOK(String version, String datos) {
        return ok + "|" + version + "|" + datos;
    }

    // mensaje error
    public static String respuestaError(String version, String motivo) {
        return error + "|" + version + "|" + motivo;
    }

    // versión no soportada
    public static String versionNoSoportada(String versionRecibida) {
        return respuestaError(versionRecibida, "Version_No_Soportada");
    }
}
