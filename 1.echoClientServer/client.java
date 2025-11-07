import java.io.*;
import java.net.*;

public class client {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 3000;

        try (
            Socket socket = new Socket(host, port);
            BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true)
        ) {
            System.out.println("Connected to server " + host + ":" + port);
            System.out.println("Type 'exit' to quit");

            String message;
            while (true) {
                System.out.print("Enter message: ");
                message = input.readLine();

                if (message.equalsIgnoreCase("exit")) {
                    break;
                }

                out.println(message);
                System.out.println("Server replied: " + in.readLine());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
