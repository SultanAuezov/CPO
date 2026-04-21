import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Task3_UseToken {
    public static void main(String[] args) throws Exception {
        System.out.println("=== TASK 3: Использование Bearer токена ===\n");

        // Этот токен вы получили в Task 2 (вставьте свой)
        String accessToken = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpZCI6MSwidXNlcm5hbWUiOiJlbWlseXMiLCJlbWFpbCI6ImVtaWx5LmpvaG5zb25AeC5kdW1teWpzb24uY29tIiwiZmlyc3ROYW1lIjoiRW1pbHkiLCJsYXN0TmFtZSI6IkpvaG5zb24iLCJnZW5kZXIiOiJmZW1hbGUiLCJpbWFnZSI6Imh0dHBzOi8vZHVtbXlqc29uLmNvbS9pY29uL2VtaWx5LzEyOCIsImlhdCI6MTc0NTI1NTUyMSwiZXhwIjoxNzQ1MjU3MzIxLCJhdWQiOiJodHRwczovL2R1bW15anNvbi5jb20iLCJpc3MiOiJodHRwczovL2R1bW15anNvbi5jb20iLCJzdWIiOiIxIn0.LGuBzVlN-5VyW8nDl_EjKtQmUYH5W_7PqVlGXjqO8Yk";

        String url = "https://dummyjson.com/auth/me";

        System.out.println("Запрашиваем: " + url);
        System.out.println("Токен: " + accessToken.substring(0, 30) + "...\n");

        // Создаём запрос с Bearer токеном
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Authorization", "Bearer " + accessToken)
                .GET()
                .build();

        // Отправляем
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("Статус ответа: " + response.statusCode());
        System.out.println("Данные пользователя:");
        System.out.println(response.body());
    }
}