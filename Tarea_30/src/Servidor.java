
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args) {
        Record record = new Record();

        try (ServerSocket servidor = new ServerSocket(8080)) {

            System.out.println("Servidor iniciado");

            while (true) {

                Socket cliente = servidor.accept();
                System.out.println("Nuevo jugador conectado");

                Jugadores jugador = new Jugadores(cliente, record);
                jugador.start();
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
