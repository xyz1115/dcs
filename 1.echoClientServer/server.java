import java.io.*;
import java.net.*;

public class server {
    public static void main(String[] args) {
        int port = 3000;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Echo Server started on port " + port);

            while (true) {
                Socket clientSocket = serverSocket.accept(); // Wait for client connection
                System.out.println("Client connected: " + clientSocket.getInetAddress() + ":" + clientSocket.getPort());

                // Create a new thread to handle the client
                new Thread(new ClientHandler(clientSocket)).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

class ClientHandler implements Runnable {
    private Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    public void run() {
        try (
            // InputStream → reads what the client sends.
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            // OutputStream → sends data back to the client.
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true)

            //Wrapping them in BufferedReader and PrintWriter makes reading/writing text easier.
        ) {
            String message;
            while ((message = in.readLine()) != null) {
                System.out.println("Received from client (" + socket.getPort() + "): " + message);
                out.println("Echo: " + message); // Send back to client
            }
        } catch (IOException e) {
            System.out.println("Client disconnected: " + socket.getPort());
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
