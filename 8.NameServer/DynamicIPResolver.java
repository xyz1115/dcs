import java.net.InetAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.Scanner;

public class DynamicIPResolver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dynamic IP Resolver. Type a website or URL (type 'exit' to quit).");

        while (true) {
            System.out.print("\nEnter website or URL: ");
            String input = sc.nextLine().trim();
            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Exiting. Bye!");
                break;
            }
            if (input.isEmpty()) {
                System.out.println("Please enter something (e.g. example.com or https://example.com).");
                continue;
            }

            String host = extractHost(input);
            if (host == null) {
                System.out.println("Couldn't parse the host from input. Try 'example.com' or 'https://example.com'.");
                continue;
            }

            try {
                InetAddress[] addresses = InetAddress.getAllByName(host);
                System.out.println("Resolved host: " + host);
                for (InetAddress addr : addresses) {
                    System.out.println("  -> " + addr.getHostAddress() + " (canonical: " +
                            addr.getCanonicalHostName() + ")");
                }
            } catch (UnknownHostException e) {
                System.out.println("Could not resolve host: " + host + " (" + e.getMessage() + ")");
            }
        }

        sc.close();
    }

    private static String extractHost(String input) {
        // If user entered a full URL, parse using URI
        try {
            if (input.contains("://")) {
                URI uri = new URI(input);
                String host = uri.getHost();
                if (host == null)
                    return input; // fallback
                // remove leading/trailing brackets for IPv6 literal URLs like http://[::1]/
                return host.startsWith("[") && host.endsWith("]") ? host.substring(1, host.length() - 1) : host;
            } else {
                // assume it's just a hostname (possibly with a trailing slash)
                if (input.endsWith("/"))
                    input = input.substring(0, input.length() - 1);
                return input;
            }
        } catch (Exception e) {
            // parsing failed — try crude fallback
            if (input.contains("/")) {
                String[] parts = input.split("/");
                return parts.length > 0 ? parts[0] : null;
            }
            return input;
        }
    }
}