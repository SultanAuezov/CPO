import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Base64;

public class Task1_BasicAuth {
    public static void main(String[] args) throws Exception {
        System.out.println("=== TASK 1: Basic Authentication ===\n");
        
        String url = "https://dummyjson.com/auth/login";
        String username = "emilys";
        String password = "emilyspass";
        
        // Кодируем логин:пароль в Base64
        String credentials = username + ":" + password;
        String encodedCredentials = Base64.getEncoder().encodeToString(credentials.getBytes());
        
        System.out.println("Логин: " + username);
        System.out.println("Пароль: " + password);
        System.out.println("Закодировано: " + encodedCredentials);
        
        // Создаём запрос
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Authorization", "Basic " + encodedCredentials)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString("{}"))
                .build();
        
        // Отправляем
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        
        System.out.println("\nСтатус ответа: " + response.statusCode());
        System.out.println("Тело ответа:");
        System.out.println(response.body());
    }
}