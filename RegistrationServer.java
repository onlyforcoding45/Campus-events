
import java.io.*;
import java.net.*;
import java.nio.file.*;
import java.util.*;
import com.sun.net.httpserver.*;

public class RegistrationServer {

    public static void main(String[] args) throws IOException {

        HttpServer server = HttpServer.create(
            new InetSocketAddress(8080), 0
        );

        server.createContext("/", exchange -> {

            String path = exchange.getRequestURI().getPath();
            
            if (path.equals("/register") &&
                exchange.getRequestMethod().equals("POST")) {

                // Read registration details
                String data = new String(
                    exchange.getRequestBody().readAllBytes()
                );

                Map<String, String> details = new HashMap<>();

                for (String item : data.split("&")) {
                    String[] parts = item.split("=", 2);

                    if (parts.length == 2) {
                        details.put(
                            URLDecoder.decode(parts[0], "UTF-8"),
                            URLDecoder.decode(parts[1], "UTF-8")
                        );
                    }
                }

                String name = details.getOrDefault("fullname", "");
                String studentId = details.getOrDefault("studentid", "");
                String email = details.getOrDefault("email", "");
                String event = details.getOrDefault("event", "");

                String response =
                    "<html><head><title>Registration</title></head><body>" +
                    "<h1>Registration Successful!</h1>" +
                    "<h3>Student Details</h3>" +
                    "<p>Name: " + name + "</p>" +
                    "<p>Student ID: " + studentId + "</p>" +
                    "<p>Email: " + email + "</p>" +
                    "<p>Selected Event: " + event + "</p>" +
                    "<p>Thank you for registering!</p>" +
                    "<a href='/'>Back to Home</a>" +
                    "</body></html>";

                exchange.getResponseHeaders().set(
                    "Content-Type", "text/html; charset=UTF-8"
                );

                byte[] result = response.getBytes("UTF-8");
                exchange.sendResponseHeaders(200, result.length);
                exchange.getResponseBody().write(result);
                exchange.close();

            } else {

                // Display the website
                String fileName = path.equals("/") ?
                    "index.html" : path.substring(1);

                Path root = Paths.get(".").toAbsolutePath().normalize();
                Path file = root.resolve(fileName).normalize();

                if (!file.startsWith(root) ||
                    !Files.exists(file) ||
                    Files.isDirectory(file)) {

                    exchange.sendResponseHeaders(404, -1);
                    exchange.close();
                    return;
                }

                String contentType = "text/html";

                if (fileName.endsWith(".css")) {
                    contentType = "text/css";
                } else if (fileName.endsWith(".jpg") ||
                           fileName.endsWith(".jpeg")) {
                    contentType = "image/jpeg";
                } else if (fileName.endsWith(".png")) {
                    contentType = "image/png";
                }

                exchange.getResponseHeaders().set(
                    "Content-Type", contentType
                );

                byte[] content = Files.readAllBytes(file);
                exchange.sendResponseHeaders(200, content.length);
                exchange.getResponseBody().write(content);
                exchange.close();
            }
        });

        server.start();

        System.out.println("Campus Event Portal is running!");
        System.out.println("Open: http://localhost:8080");
    }
}
