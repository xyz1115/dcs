
### Berkeley’s algorithm ensures all machines in a distributed system agree on a common average time, using message exchanges and delay compensation.

##🧮 Steps in Berkeley’s Algorithm

1. Step 1: Master Node Selection
- One node (the master) coordinates synchronization.
- Others are slaves (clients).

| Concept                | Description                                                  |
| ---------------------- | ------------------------------------------------------------ |
| **Clock Drift**        | Natural difference in time among computers.                  |
| **Goal**               | Keep all system clocks synchronized.                         |
| **Berkeley Algorithm** | Averages all node times to reach a common group time.        |
| **Server (Master)**    | Coordinates synchronization and distributes time.            |
| **Client (Slave)**     | Calculates offset from the server’s time.                    |
| **Round Trip Delay**   | Network delay estimated via send/receive timing.             |
| **Offset**             | Difference between local and server time.                    |
| **Average Difference** | Absolute time difference — the amount by which you’d adjust. |

