import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

/*
El cliente envia la cadena.
Ejemplo:
1.0|SORT|hola mundo

y aqui leemos esa peticion
 */
public class Cliente {

    public static final String HOST = "localhost";
    public static final int PUERTO = 5001;

    public static void main(String[] args) {

        try (
                Socket socket = new Socket(HOST, PUERTO);
                BufferedReader entrada = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                PrintWriter salida = new PrintWriter(
                        socket.getOutputStream(), true);
                Scanner teclado = new Scanner(System.in)) {

            System.out.println("Conectado al servidor");
            System.out.println("Introduce la peticion completa:");
            System.out.println("Ejemplo: 1.0|SORT|mon hola ahir");

            while (true) {

                System.out.print("-> ");
                String linea = teclado.nextLine();

                // Enviamos lo que escribe el usuario
                salida.println(linea);

                // Leemos la respuesta del servidor
                String respuesta = entrada.readLine();
                System.out.println("Resultado: " + respuesta);
            }

        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }
}
