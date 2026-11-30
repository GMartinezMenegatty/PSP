
import java.io.*;
import java.net.Socket;
import java.util.Random;

public class Jugadores extends Thread {

    private Socket cliente;
    private Record record;

    private String nombre;
    private int numeroSecreto;
    private int intentos = 0;
    private boolean identificado = false;
    private boolean acertado = false;

    public Jugadores(Socket cliente, Record record) {

        this.cliente = cliente;
        this.record = record;

        Random random = new Random();
        numeroSecreto = random.nextInt(100) + 1;
    }

    @Override
    public void run() {
        try (Socket socket = cliente;

             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter salida = new PrintWriter(socket.getOutputStream(), true)) {

            String mensaje;

            while ((mensaje = entrada.readLine()) != null) {
                mensaje = mensaje.trim();

                // Identificación del jugador
                if (!identificado) {
                    if (mensaje.startsWith("HOLA ")) {
                        nombre = mensaje.substring(5).trim();

                        if (nombre.isEmpty()) {
                            salida.println("Identifícate con HOLA");
                        } else {
                            identificado = true;
                            salida.println("OK Hola, " + nombre);
                        }
                    } else {
                        salida.println("Identifícate con HOLA");
                    }
                    continue;
                }

                // Finalizar conexión
                if (mensaje.equalsIgnoreCase("ADIOS")) {
                    salida.println("OK Hasta luego");
                    break;
                }

                // Consultar el récord
                if (mensaje.equalsIgnoreCase("RECORD")) {
                    salida.println(record.getRecord());
                    continue;
                }

                // Comprobar el número
                try {
                    int numero = Integer.parseInt(mensaje);
                    if (numero < 1 || numero > 100) {
                        salida.println("Comando no válido");
                        continue;
                    }
                    if (!acertado) {
                        intentos++;
                    }
                    if (numero < numeroSecreto) {
                        salida.println("MAYOR");

                    } else if (numero > numeroSecreto) {
                        salida.println("MENOR");

                    } else {
                        if (!acertado) {
                            record.actualizarRecord(nombre, intentos);
                            acertado = true;
                        }
                        salida.println("ACIERTO en " + intentos + " intentos");
                    }
                } catch (NumberFormatException e) {
                    salida.println("Comando no válido");
                }
            }
        } catch (IOException e) {
            System.out.println("Conexión interrumpida");
        } finally {
            System.out.println("Jugador desconectado: " + nombre);
        }
    }
}
