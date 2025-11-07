import java.io.*;
import java.net.*;
import java.util.*;

public class Client {
    public static void main(String[] args) {
        String serverAddress = "localhost";
        int port = 8888;

        try (Socket socket = new Socket(serverAddress, port);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            System.out.println("Connected to server.");
            
            //Records the local time before (t1) and after (t2) receiving data.This gives the total round-trip delay (RTT).
            long t1 = System.currentTimeMillis(); // before receiving
            String timeString = in.readLine();
            long t2 = System.currentTimeMillis(); // after receiving

            if (timeString != null) {
                // Calculates how far the local time differs from the server’s time, accounting
                // for half of the delay (since delay applies both ways).
                long serverTime = Long.parseLong(timeString);
                long roundTripDelay = t2 - t1;
                long offset = serverTime - (t1 + roundTripDelay / 2);

                // Average difference (estimated difference between clocks)
                long average_diff = Math.abs(offset);

                System.out.println("Local time before sync: " + new Date(t1));
                System.out.println("Server time received: " + new Date(serverTime));
                System.out.println("Average difference (average_diff): " + average_diff + " ms\n");

            } else {
                System.out.println("Received null from server!");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
