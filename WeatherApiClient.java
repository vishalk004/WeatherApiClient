import java.net.http.*;
import java.net.URI;
import java.io.IOException;

public class WeatherApiClient {

    private static final double DEFAULT_LAT = 17.3850;
    private static final double DEFAULT_LON = 78.4867;

    public static void main(String[] args) throws IOException, InterruptedException {

        double lat = DEFAULT_LAT;
        double lon = DEFAULT_LON;

        if (args.length == 2) {
            try {
                lat = Double.parseDouble(args[0]);
                lon = Double.parseDouble(args[1]);
            } catch (Exception e) {
                System.out.println("Invalid coordinates, using default Hyderabad values.");
            }
        }

        String apiUrl = String.format(
            "https://api.open-meteo.com/v1/forecast?latitude=%f&longitude=%f&current=temperature_2m,wind_speed_10m",
            lat, lon
        );

        System.out.println("Fetching weather from:");
        System.out.println(apiUrl);

        // Modern Java HttpClient
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(apiUrl))
            .GET()
            .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        String json = response.body();

        // Print part of JSON
        System.out.println("\nRaw JSON (first 300 chars):");
        System.out.println(json.substring(0, Math.min(300, json.length())));

        // Parse fields manually (clean + reliable)
        String timezone = extractString(json, "\"timezone\":\"", "\"");
        Double temperature = extractNumber(json, "\"temperature_2m\":");
        Double wind = extractNumber(json, "\"wind_speed_10m\":");

        System.out.println("\n===== Parsed Weather Data =====");
        System.out.printf("Location (lat, lon): %.4f, %.4f%n", lat, lon);
        System.out.println("Timezone: " + timezone);
        System.out.println("Temperature: " + temperature + " °C");
        System.out.println("Wind Speed: " + wind + " m/s");
    }

    // Extract a string value
    private static String extractString(String json, String key, String end) {
        int start = json.indexOf(key);
        if (start == -1) return "N/A";
        start += key.length();
        int stop = json.indexOf(end, start);
        if (stop == -1) return "N/A";
        return json.substring(start, stop);
    }

    // Extract a number (safe parsing)
    private static Double extractNumber(String json, String key) {
        int start = json.indexOf(key);
        if (start == -1) return null;
        start += key.length();

        StringBuilder sb = new StringBuilder();

        while (start < json.length()) {
            char c = json.charAt(start);
            if ((c >= '0' && c <= '9') || c == '.' || c == '-') {
                sb.append(c);
            } else if (sb.length() > 0) {
                break;
            }
            start++;
        }

        try {
            return Double.parseDouble(sb.toString());
        } catch (Exception e) {
            return null;
        }
    }
}
