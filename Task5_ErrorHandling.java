import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Task5_ErrorHandling {
    public static void main(String[] args) {
        System.out.println("=== TASK 5: Обработка ошибок авторизации ===\n");

        // Тест 1: Неверный пароль
        System.out.println("ТЕСТ 1: Неверный пароль");
        testLogin("emilys", "wrongpassword");

        System.out.println("\n---\n");

        // Тест 2: Несуществующий пользователь
        System.out.println("ТЕСТ 2: Несуществующий пользователь");
        testLogin("unknown_user", "anypass");

        System.out.println("\n---\n");

        // Тест 3: Пустые данные
        System.out.println("ТЕСТ 3: Пустые данные");
        testLogin("", "");
    }

    static void testLogin(String username, String password) {
        try {
            String url = "https://dummyjson.com/auth/login";
            String jsonBody = String.format("""
                    {
                        "username": "%s",
                        "password": "%s"
                    }
                    """, username, password);

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            int statusCode = response.statusCode();
            String body = response.body();

            if (statusCode == 200) {
                System.out.println("✓ Успешный вход!");
                System.out.println("Токен получен");
            } else if (statusCode == 400) {
                System.out.println("✗ Ошибка 400: Неверные данные");
                System.out.println("Сообщение: " + body);
            } else if (statusCode == 401) {
                System.out.println("✗ Ошибка 401: Не авторизован");
                System.out.println("Сообщение: " + body);
            } else {
                System.out.println("✗ Неизвестная ошибка: " + statusCode);
                System.out.println(body);
            }

        } catch (Exception e) {
            System.out.println("✗ Исключение: " + e.getMessage());
        }
    }
}