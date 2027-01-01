import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class RaceTest {

    public static void main(String[] args) {
        HttpClient client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_1_1)
                .build();

        String json = "{\"flightNumber\":\"CA303\",\"passengerName\":\"Race Tester\",\"email\":\"race@example.com\"}";

        List<CompletableFuture<HttpResponse<String>>> requests = new ArrayList<>();

        for (int i = 1; i <= 20; i++) {
            HttpRequest request = HttpRequest.newBuilder(URI.create("http://localhost:8080/api/bookings"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();
            requests.add(client.sendAsync(request, HttpResponse.BodyHandlers.ofString()));
        }

        int booked = 0;
        int soldOut = 0;

        for (CompletableFuture<HttpResponse<String>> request : requests) {
            int status = request.join().statusCode();
            if (status == 201) {
                booked++;
            } else if (status == 409) {
                soldOut++;
            }
        }

        System.out.println("Booked: " + booked + "   Sold out: " + soldOut);
    }
}