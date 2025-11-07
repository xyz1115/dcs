WHat's a Socket?
- an endpoint for sending or receiving data across a computer network
- a combination of an IP address and a port number
- In this program, we use sockets to establish communication between the echo client and server.

What's an Thread?
- smallest unit of execution within a process
- multiple threads can exist within one process, sharing resources such as memory, while different processes do not share these resources
- In this program, we create a thread for each client connection to handle multiple clients concurrently.

OOPs Concepts Used:
1. Classes and Objects:
    - The program defines two main classes: EchoServer and ClientHandler.
2. Inheritance:
    - The ClientHandler class extends the Thread class, inheriting its properties and methods to create a new thread for each client connection.
3. Encapsulation:
    - The program encapsulates the functionality related to handling client connections within the ClientHandler class, keeping the code organized and modular.
4. Abstraction:
    - The program abstracts the details of socket communication and threading, allowing users to focus on the high-level functionality of the echo server without needing to understand the underlying implementation details.

Examples of Echo Server in Real Life:
1. Chat Applications:
    - Echo servers can be used in chat applications to test the connectivity and responsiveness of the server
2. Network Diagnostics:
    - Echo servers are often used in network diagnostics tools to verify that data can be sent and received correctly over a network.


