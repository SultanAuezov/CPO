import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Task2_GetToken {
    public static void main(String[] args) throws Exception {
        System.out.println("=== TASK 2: Получение Bearer токена ===\n");

        String url = "https://dummyjson.com/auth/login";

        // JSON тело запроса
        String jsonBody = """
                {
                    "username": "emilys",
                    "password": "emilyspass",
                    "expiresInMins": 30
                }
                """;

        System.out.println("Отправляем запрос:");
        System.out.println(jsonBody);

        // Создаём запрос
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        // Отправляем
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("\nСтатус ответа: " + response.statusCode());
        System.out.println("Полный ответ:");
        System.out.println(response.body());

        // Извлекаем токен (простой парсинг)
        String body = response.body();
        if (body.contains("\"accessToken\"")) {
            int start = body.indexOf("\"accessToken\"") + 14;
            int end = body.indexOf("\"", start);
            String token = body.substring(start, end);
            System.out.println("\n✓ Извлечённый токен: " + token);
        }
    }
}