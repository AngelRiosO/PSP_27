import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) {
        // Creo proceso: 4 ping a localhost  (-c 4 termina)
        ProcessBuilder processBuilder = new ProcessBuilder("ping", "-c", "4", "localhost");

        try {
            // Lanzamos proceso
            Process proceso = processBuilder.start();

            // 1. Comprobamos si esta vivo
            System.out.println("Esta vivo?: " + proceso.isAlive());

            // 2. Info proceso
            ProcessHandle.Info info = proceso.info();
            System.out.println("PID: " + proceso.pid());
            System.out.println("Comando: " + String.join(" ", processBuilder.command()));
            System.out.println("Argumentos: " + String.join(" ", info.arguments().orElse(new String[0])));
            System.out.println("Usuario: " + info.user().orElse("Desconocido"));

            // 3. Resultado del ping
            System.out.println("--- Resultado ---");
            BufferedReader lector = new BufferedReader(new InputStreamReader(proceso.getInputStream()));
            lector.lines().forEach(System.out::println);

            // 4. Esperamos termine proceso
            int codigoSalida = proceso.waitFor();

            // 5. Resultado final y sigue vivo?
            System.out.println("--- Resultado final ---");
            System.out.println("Código de salida: " + codigoSalida);
            System.out.println("Está vivo?: " + proceso.isAlive());

        } catch (IOException e) {
            // Error al lanzar el proceso o leer salida
            System.out.println("Error al ejecutar el proceso: " + e.getMessage());
        } catch (InterruptedException e) {
            // Espera de waitFor interrumpida
            Thread.currentThread().interrupt();
            System.out.println("Se ha interrumpido la espera del proceso");
        }
    }
}