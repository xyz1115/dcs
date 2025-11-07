import java.util.concurrent.atomic.AtomicInteger;

class Process extends Thread {
    private int id;
    private AtomicInteger activeProcesses;

    public Process(int id, AtomicInteger activeProcesses) {
        this.id = id;
        this.activeProcesses = activeProcesses;
    }

    @Override
    public void run() {
        try {
            System.out.println("Process " + id + " started execution.");

            // Simulate independent execution
            Thread.sleep((long) (Math.random() * 5000));

            System.out.println("Process " + id + " finished execution.");

            // Decrement active process count
            activeProcesses.decrementAndGet();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

class TerminationDetector extends Thread {
    private AtomicInteger activeProcesses;

    public TerminationDetector(AtomicInteger activeProcesses) {
        this.activeProcesses = activeProcesses;
    }

    @Override
    public void run() {
        while (true) {
            if (activeProcesses.get() == 0) {
                System.out.println("All processes have terminated. Termination detected!");
                break;
            }
            try {
                Thread.sleep(500); // check periodically
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class TerminationDetectionMain {
    public static void main(String[] args) {
        int numProcesses = 5;
        AtomicInteger activeProcesses = new AtomicInteger(numProcesses);

        // Start processes
        for (int i = 1; i <= numProcesses; i++) {
            new Process(i, activeProcesses).start();
        }

        // Start termination detector
        new TerminationDetector(activeProcesses).start();
    }
}
