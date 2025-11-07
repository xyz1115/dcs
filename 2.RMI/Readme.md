What is RMI?
- Remote Method Invocation (RMI) is a Java API that allows an object running in one JVM to invoke methods on an object located in another JVM.
- It hides network complexity, allowing you to call remote methods as if they’re local.
- Stub & Skeleton Layer
    • Client-side proxy (stub) and server-side skeleton handle marshalling/unmarshalling of parameters
    • Stub acts as client-side representative of remote object
    • Skeleton receives requests and dispatches to actual implementation

The Problem It Solves( In distributed systems):
- You may have multiple computers (nodes) doing work.
    You want one machine (client) to request computation from another (server).

- RMI lets you do this seamlessly:
    Client and server talk in terms of Java objects and methods instead of raw network packets.The RMI system hides all the network communication, serialization, and protocol details.

| Concept                 | Explanation                                              |
| ----------------------- | -------------------------------------------------------- |
| **RMI**                 | Allows methods on remote JVMs to be invoked as if local. |
| **Remote Interface**    | Defines what can be called remotely.                     |
| **Stub**                | Local proxy that handles network communication.          |
| **UnicastRemoteObject** | Enables remote access to the object.                     |
| **RMI Registry**        | Name directory for remote objects.                       |
| **Marshalling**         | Converting data to bytes for transmission.               |
| **Transparency**        | Client code looks exactly like a local method call.      |

How RMI Works Step-by-Step:
| Step | Description                                                                            |
| ---- | -------------------------------------------------------------------------------------- |
| 1    | Server creates a remote object (AdderRemote).                                          |
| 2    | Server “binds” that object with a name (`vinay`) in RMI Registry.                      |
| 3    | Client contacts Registry using that name.                                              |
| 4    | Client gets a *stub* (a proxy object).                                                 |
| 5    | Client calls `stub.add(x, y)`.                                                         |
| 6    | Stub serializes (marshals) the arguments and sends to the server.                      |
| 7    | Server’s RMI runtime receives, deserializes (unmarshals), and calls the actual method. |
| 8    | Server computes result, serializes it, sends it back to client.                        |
| 9    | Stub receives response and returns it to your code as if it were local.                |

OOPs Concepts Used:
1. Classes and Objects:
    - The program defines multiple classes: Adder (remote interface), AdderRemote (implementation), Server, and Client.
2. Inheritance:
    - The AdderRemote class extends UnicastRemoteObject, inheriting its properties and methods to enable remote access.
3. Encapsulation:
    - The program encapsulates the remote method functionality within the AdderRemote class, keeping the code organized and modular.
4. Abstraction:
    - The program abstracts the details of remote method invocation, allowing users to focus on high-level functionality without needing to understand the underlying network communication.