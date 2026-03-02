import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ConversorApp {
    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);
        ConsultaMoneda consulta = new ConsultaMoneda();
        List<String> historial = new ArrayList<>();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        while (true) {
            System.out.println("""
                ******************************************
                ¡BIENVENIDO AL CONVERSOR DE MONEDAS!
                
                ¿Que deseas hacer?
                
                1) Realizar una conversión
                2) Buscar una moneda (ej: 'Peso' o 'MXN')
                3) Ver todas las monedas disponibles
                4) Salir
                ******************************************
                Elije una opción:""");

            String opcion = lectura.nextLine();

            if (opcion.equals("4")) break;

            switch (opcion) {
                case "1" -> {
                    try {
                        System.out.print("Código moneda ORIGEN (ej: USD): ");
                        String base = lectura.nextLine().toUpperCase();
                        System.out.print("Código moneda DESTINO (ej: MXN): ");
                        String destino = lectura.nextLine().toUpperCase();
                        System.out.print("Cantidad que deseas convertir: ");
                        double monto = Double.parseDouble(lectura.nextLine());

                        MonedaRecord res = consulta.realizarConversion(base, destino, monto);

                        String resultadoMsg = String.format("%.2f [%s] ==> %.2f [%s]",
                                monto, base, res.conversion_result(), destino);

                        System.out.println("\n>>> " + resultadoMsg + "\n");
                        historial.add(dtf.format(LocalDateTime.now()) + " - " + resultadoMsg);

                    } catch (NumberFormatException e) {
                        System.out.println("Error: Ingrese un valor numérico válido.");
                    } catch (Exception e) {
                        System.out.println("Ocurrió un error: " + e.getMessage());
                    }
                }
                case "2" -> {
                    System.out.print("Escriba el nombre o código a buscar (ej: PESO, MXN): ");
                    String busqueda = lectura.nextLine();
                    consulta.buscarYMostrarMonedas(busqueda);
                }
                case "3" -> consulta.buscarYMostrarMonedas("");

                default -> System.out.println("Opción no válida.");
            }
        }

        // Mostrar historial al finalizar
        System.out.println("\n--- RESUMEN DE OPERACIONES ---");
        if (historial.isEmpty()) {
            System.out.println("No se realizaron conversiones.");
        } else {
            historial.forEach(System.out::println);
        }
        System.out.println("\n¡Gracias por usar el sistema! Hasta la próxima...");
    }
}