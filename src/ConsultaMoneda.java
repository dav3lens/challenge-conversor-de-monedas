import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaMoneda {
    private final String apiKey = "97ff4e40c78ca275ab6949f7";

    // Método para la conversión
    public MonedaRecord realizarConversion(String base, String destino, double cantidad) {
        URI direccion = URI.create("https://v6.exchangerate-api.com/v6/" + apiKey + "/pair/" + base + "/" + destino + "/" + cantidad);
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(direccion).build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return new Gson().fromJson(response.body(), MonedaRecord.class);
        } catch (Exception e) {
            throw new RuntimeException("Error: No se pudo conectar para la conversión.");
        }
    }

    // Método para el BUSCADOR con descripción de país/moneda
    public void buscarYMostrarMonedas(String terminoBusqueda) {
        URI direccion = URI.create("https://v6.exchangerate-api.com/v6/" + apiKey + "/codes");
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(direccion).build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            JsonObject jsonObject = JsonParser.parseString(response.body()).getAsJsonObject();
            JsonArray codigosSoportados = jsonObject.getAsJsonArray("supported_codes");

            System.out.println("\n--- RESULTADOS ---");
            boolean encontrado = false;

            for (JsonElement elemento : codigosSoportados) {
                JsonArray par = elemento.getAsJsonArray();
                String codigo = par.get(0).getAsString();
                String nombre = par.get(1).getAsString();

                // Filtrar por término de búsqueda (ignora mayúsculas/minúsculas)
                if (codigo.contains(terminoBusqueda.toUpperCase()) ||
                        nombre.toLowerCase().contains(terminoBusqueda.toLowerCase())) {
                    System.out.printf("%-7s | %s%n", codigo, nombre);
                    encontrado = true;
                }
            }

            if (!encontrado) System.out.println("No se encontraron coincidencias.");
            System.out.println("------------------\n");

        } catch (Exception e) {
            System.out.println("Error al obtener la lista de monedas.");
        }
    }
}