
import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {

        try (Socket socket = new Socket("localhost", 8080);
             Scanner sc = new Scanner(System.in);

             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter salida = new PrintWriter(socket.getOutputStream(), true)) {

            System.out.println("Conectado al servidor");

            System.out.print("Introduce tu nombre: ");
            String nombre = sc.nextLine();

            salida.println("HOLA " + nombre);

            System.out.println(entrada.readLine());

            System.out.println("Adivina un número del 1 al 100");
            System.out.println("RECORD - Consultar récord");
            System.out.println("ADIOS - Salir");

            while (true) {
                System.out.print("Introduce un comando: ");

                if (!sc.hasNextLine()) {
                    break;
                }

                String mensaje = sc.nextLine();
                salida.println(mensaje);
                String respuesta = entrada.readLine();

                if (respuesta == null) {
                    System.out.println("Servidor desconectado");
                    break;
                }
                System.out.println(respuesta);

                if (mensaje.trim().equalsIgnoreCase("ADIOS")) {
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println("Error de comunicación con el servidor");
        }
    }
}
