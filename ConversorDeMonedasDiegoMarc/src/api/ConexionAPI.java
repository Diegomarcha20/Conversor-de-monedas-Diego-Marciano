package api;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConexionAPI {
    // La clave se lee de la variable de entorno EXCHANGE_RATE_API_KEY para no publicarla en el código.
    private static final String URL_API = "https://v6.exchangerate-api.com/v6/";

    private static String obtenerApiKey() {
        String clave = System.getenv("EXCHANGE_RATE_API_KEY");
        if (clave == null || clave.isBlank()) {
            throw new IllegalStateException(
                    "Falta la variable de entorno EXCHANGE_RATE_API_KEY (obtén una gratis en https://www.exchangerate-api.com).");
        }
        return clave.trim();
    }

    public static String obtenerTasaCambio(String monedaOrigen, String monedaDestino) throws Exception {
        String urlBase = URL_API + obtenerApiKey() + "/pair/";
        HttpClient cliente = HttpClient.newHttpClient();
        HttpRequest solicitud = HttpRequest.newBuilder()
                .uri(URI.create(urlBase + monedaOrigen + "/" + monedaDestino))
                .build();

        HttpResponse<String> respuesta = cliente.send(solicitud, HttpResponse.BodyHandlers.ofString());
        if (respuesta.statusCode() != 200) {
            throw new RuntimeException("Error en la API: " + respuesta.body());
        }
        return respuesta.body();
    }
}