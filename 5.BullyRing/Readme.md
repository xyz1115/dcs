# Bully Ring Algorithm

- Election Algorithms are used in systems of multiple processes to automatically detect the failure of the current coordinator (leader) and select a new one.

## Bully Ring Algorithm?
- The process with the highest ID (or priority number) becomes the coordinator.
- The Bully Algorithm ensures that when the coordinator fails, the highest-ID alive process becomes the new coordinator, by “bullying” others.

### Steps of the Bully Algorithm


1. Step 1️⃣ — Coordinator Crashes
   - The system detects that the coordinator (highest ID) is not responding.

2. Step 2️⃣ — Election Initiation
   - The process that notices the crash starts an election:
   - It sends an ELECTION message to all higher-ID processes.

3. Step 3️⃣ — Responses
   - If any higher-ID process is alive, it replies “OK” (I’m alive).
   - The initiator waits for a response:
   - If no higher process responds → initiator becomes the new coordinator.
   - If one or more respond → one of them will continue the election process upward.

4. Step 4️⃣ — New Coordinator
   - Finally, the process with the highest ID still alive becomes the new coordinator and sends a COORDINATOR message to all.

5. Step 5️⃣ — Recovery
   - If the crashed coordinator recovers, it checks if its ID is highest; if yes, it reclaims leadership.



## Ring Algorithm?
- elect a coordinator (leader) among n processes arranged in a logical ring.

### Basic idea

1. When a process notices the coordinator failed, it initiates an election.
2. The initiator sends an election message around the ring. The message carries candidate IDs (or the maximum ID seen).
3. Each process that receives the election message appends or compares its ID and forwards the message to the next process.
4. When the message comes back to the initiator, the collected information reveals the highest ID among alive processes.
5. The highest ID becomes coordinator; optionally a second message circulates to announce the winner.

### Example run (how the algorithm behaves)

Suppose processes (indices 0..4) with IDs [10, 20, 30, 40, 50].

1. Initial coordinator = max ID = 50.
    - Crash index 4 (ID 50). Now coordinator is gone.
    - Initiator index 1 (ID 20) starts election.
    - Message sequence printed:
```bash
        Process 20 send message to 30
        Process 30 send message to 40
        Process 40 send message to 50
        Process 50 has crashed. Skipping message.
        Process 10 send message to 20
        ...
```

2. The algorithm finds max = 40 (ID 40) and returns 40 as new coordinator.

3. If later the process with ID 50 recovers, you can either:
   - Make it initiate election and it will become new coordinator (since 50 > 40), or
   - Have 50 automatically reclaim if policy allows.