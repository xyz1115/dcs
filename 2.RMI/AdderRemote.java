// remote implementation
import java.rmi.*;
import java.rmi.server.*;

public class AdderRemote extends UnicastRemoteObject implements Adder {
    AdderRemote() throws RemoteException {
        super();
    }

    public int add(int x, int y, int clientPort) {
        int sum = x + y;
        try {
            String clientHost = RemoteServer.getClientHost();
            System.out.println("Client [" + clientHost + ":" + clientPort + "] requested: " + x + " + " + y);
            System.out.println("Sum is: " + sum);
        } catch (Exception e) {
            System.out.println("Could not fetch client host. Request: " + x + " + " + y + " = " + sum);
        }
        return sum;
    }
}


// extends UnicastRemoteObject: This automatically makes the object accessible
// remotely (exports it to RMI runtime)

// Uses RemoteServer.getClientHost() to find the client’s IP — shows how RMI
// tracks client identity.

// Behind the scenes: RMI creates a skeleton (on server) and stub (on client).
// When the client calls add(), the stub forwards that call across the network to this implementation.