import java.util.Scanner;

public class DistanceVector {
    private static final int INF = 999;

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number of nodes: ");
        int n = in.nextInt();
        int[][] cost = new int[n][n];
        int[][] distance = new int[n][n];
        int[][] next = new int[n][n];

        System.out.println("Enter the cost matrix (0 means no direct link):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int value = in.nextInt();
                cost[i][j] = i == j ? 0 : value == 0 ? INF : value;
                distance[i][j] = cost[i][j];
                next[i][j] = j;
            }
        }

        boolean changed;
        do {
            changed = false;
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    for (int via = 0; via < n; via++) {
                        if (distance[i][via] != INF && distance[via][j] != INF
                                && distance[i][j] > distance[i][via] + distance[via][j]) {
                            distance[i][j] = distance[i][via] + distance[via][j];
                            next[i][j] = next[i][via];
                            changed = true;
                        }
                    }
                }
            }
        } while (changed);

        for (int router = 0; router < n; router++) {
            System.out.println("Routes from router " + router + ":");
            for (int destination = 0; destination < n; destination++) {
                String hop = distance[router][destination] == INF
                        ? "unreachable" : Integer.toString(next[router][destination]);
                String costText = distance[router][destination] == INF
                        ? "infinity" : Integer.toString(distance[router][destination]);
                System.out.printf("To %d via %s, distance %s%n", destination, hop, costText);
            }
        }
        in.close();
    }
}
