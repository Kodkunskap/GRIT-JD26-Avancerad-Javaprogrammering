import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class DemoHttpClient {

    public static final URI RANDOM_JOKE = URI.create("https://api.chucknorris.io/jokes/random");
    public static final URI POSTS = URI.create("https://jsonplaceholder.typicode.com/posts");

    // En HttpClient kan (och bör) återanvändas för många anrop
    private static final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .followRedirects(HttpClient.Redirect.NORMAL)
            .version(HttpClient.Version.HTTP_1_1)
            .build();

    // ObjectMapper - del av Jackson används för att konvertera till och från JSON/Java Objekt
    private static final ObjectMapper mapper = new ObjectMapper();

    public static String get(URI uri) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(uri)
                .header("Accept", "application/json")
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IllegalStateException("Oväntad status " +  response.statusCode() + " från " + uri);
        }

        return response.body();
    }

    public static ChuckNorris fetchAsPojo(URI uri) throws IOException, InterruptedException {
        String json = get(uri);
        return mapper.readValue(json, ChuckNorris.class);
    }

    /** POST med JSON-body. Servern svarar 201 Created när resursen skapats. */
    public static String postJson(URI uri, Object data) throws IOException, InterruptedException {
        String json = mapper.writeValueAsString(data);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(uri)
                .timeout(Duration.ofSeconds(5))
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 201) {
            throw new IllegalStateException("Oväntad status " + response.statusCode() + " från " + uri);
        }
        return response.body();
    }

}
