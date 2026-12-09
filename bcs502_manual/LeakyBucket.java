import java.util.Scanner;

public class LeakyBucket {
    private static int leak(int queued, int rate) {
        return Math.min(queued, rate);
    }

    private static void printRow(int second, int received, int sent, int queued, int dropped) {
        System.out.printf("%6d | %8d | %4d | %4d | %7d%n",
                second, received, sent, queued, dropped);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter bucket size: ");
        int capacity = in.nextInt();
        System.out.print("Enter output rate: ");
        int rate = in.nextInt();
        System.out.print("Enter seconds to simulate: ");
        int seconds = in.nextInt();
        if (capacity < 0 || rate <= 0 || seconds < 0) {
            System.out.println("Bucket size and seconds must be non-negative; rate must be positive.");
            in.close();
            return;
        }
        int[] packets = new int[seconds];
        for (int i = 0; i < seconds; i++) {
            System.out.print("Packets arriving at second " + (i + 1) + ": ");
            packets[i] = in.nextInt();
        }

        System.out.println("Second | Received | Sent | Left | Dropped");
        int queued = 0;
        for (int i = 0; i < seconds; i++) {
            int total = queued + packets[i];
            int dropped = Math.max(0, total - capacity);
            queued = Math.min(total, capacity);
            int sent = leak(queued, rate);
            queued -= sent;
            printRow(i + 1, packets[i], sent, queued, dropped);
        }
        for (int second = seconds + 1; queued > 0; second++) {
            int sent = leak(queued, rate);
            queued -= sent;
            printRow(second, 0, sent, queued, 0);
        }
        in.close();
    }
}
