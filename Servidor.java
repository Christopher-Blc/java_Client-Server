import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

/*
el servidor escucha al cliente , 
crea un hilo por cliente 
y puede procesar varias peticiones a la vez
 */
public class Servidor {

    public static final int PUERTO = 5001;

    public static void main(String[] args) {

        try (ServerSocket servidor = new ServerSocket(PUERTO)) {

            System.out.println("Servidor iniciado en el puerto " + PUERTO);

            while (true) {

                Socket cliente = servidor.accept();
                System.out.println("Cliente conectado");

                // Se crea un hilo para atender al cliente
                new Thread(new ManejadorCliente(cliente)).start();
            }

        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }
}

/*
 * Clase que gestiona la comunicacion con un cliente
 */
class ManejadorCliente implements Runnable {

    private Socket socket;

    public ManejadorCliente(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        try (
                BufferedReader entrada = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                PrintWriter salida = new PrintWriter(
                        socket.getOutputStream(), true)) {

            String linea;

            // El servidor acepta múltiples peticiones del mismo cliente
            while ((linea = entrada.readLine()) != null) {

                // Comprobamos si la petición es válida según el protocolo
                if (!Protocolo.esPeticionValida(linea)) {
                    salida.println(Protocolo.respuestaError("1.0", "Peticion_Invalida"));
                    continue;
                }

                Peticion peticion = new Peticion(linea);

                // Si el cliente envía QUIT, se cierra la conexión
                if (peticion.getComando().equals(Protocolo.quit)) {
                    salida.println(Protocolo.respuestaOK(peticion.getVersion(), "Conexion_Cerrada"));
                    break;
                }

                // Si el comando es SORT, se ordenan las palabras
                if (peticion.getComando().equals(Protocolo.sort)) {

                    String[] palabras = peticion.getCadenas().split(" ");

                    Utilidades util = new Utilidades();
                    String[] ordenadas = util.Ordenar(palabras);

                    String resultado = String.join(" ", ordenadas);

                    String respuesta = Protocolo.respuestaOK(
                            peticion.getVersion(), resultado);

                    salida.println(respuesta);
                }
            }

            socket.close();
            System.out.println("Cliente desconectado");

        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }
}
