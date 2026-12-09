import java.util.Scanner;

public class BellmanFord {
    private static final int INF = Integer.MAX_VALUE / 4;

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number of vertices: ");
        int n = in.nextInt();
        int[][] cost = new int[n][n];
        System.out.println("Enter the weighted matrix (0 means no edge):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int value = in.nextInt();
                cost[i][j] = i == j ? 0 : value == 0 ? INF : value;
            }
        }

        System.out.print("Enter source vertex (1 to " + n + "): ");
        int source = in.nextInt() - 1;
        int[] distance = new int[n];
        java.util.Arrays.fill(distance, INF);
        distance[source] = 0;

        for (int pass = 1; pass < n; pass++) {
            boolean changed = false;
            for (int from = 0; from < n; from++) {
                if (distance[from] == INF) continue;
                for (int to = 0; to < n; to++) {
                    if (cost[from][to] != INF
                            && distance[to] > distance[from] + cost[from][to]) {
                        distance[to] = distance[from] + cost[from][to];
                        changed = true;
                    }
                }
            }
            if (!changed) break;
        }

        for (int from = 0; from < n; from++) {
            if (distance[from] == INF) continue;
            for (int to = 0; to < n; to++) {
                if (cost[from][to] != INF
                        && distance[to] > distance[from] + cost[from][to]) {
                    System.out.println("The graph contains a negative-weight cycle.");
                    in.close();
                    return;
                }
            }
        }

        for (int vertex = 0; vertex < n; vertex++) {
            String value = distance[vertex] == INF ? "unreachable" : "" + distance[vertex];
            System.out.printf("Distance from %d to %d: %s%n", source + 1, vertex + 1, value);
        }
        in.close();
    }
}
