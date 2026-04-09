import java.util.*;

public class Main18 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter number of vertices: ");
            int n = sc.nextInt();
            int[][] graph = new int[n][n];

            System.out.println("Enter adjacency matrix (use 0 for no edge):");
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    graph[i][j] = sc.nextInt();
                }
            }

            System.out.print("Enter source vertex (0 to " + (n - 1) + "): ");
            int src = sc.nextInt();
            System.out.print("Enter destination vertex (0 to " + (n - 1) + "): ");
            int dest = sc.nextInt();

            int[] parents = new int[n];
            int[] dist = dijkstra(graph, src, parents);

            if (dist[dest] == Integer.MAX_VALUE) {
                System.out.println("There is no path from " + src + " to " + dest);
            } else {
                System.out.println("Shortest distance from " + src + " to " + dest + " is " + dist[dest]);
                System.out.print("Path: ");
                printPath(dest, parents);
                System.out.println();
            }
        }
    }

    private static int[] dijkstra(int[][] graph, int src, int[] parent) {
        int n = graph.length;
        boolean[] visited = new boolean[n];
        int[] dist = new int[n];

        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        dist[src] = 0;

        for (int i = 0; i < n - 1; i++) {
            int u = minDistance(dist, visited);
            if (u == -1) break; 
            visited[u] = true;

            for (int v = 0; v < n; v++) {
                if (!visited[v] && graph[u][v] != 0 && dist[u] != Integer.MAX_VALUE
                        && dist[u] + graph[u][v] < dist[v]) {
                    dist[v] = dist[u] + graph[u][v];
                    parent[v] = u;
                }
            }
        }
        return dist;
    }

    private static int minDistance(int[] dist, boolean[] visited) {
        int min = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int v = 0; v < dist.length; v++) {
            if (!visited[v] && dist[v] < min) {
                min = dist[v];
                minIndex = v;
            }
        }
        return minIndex;
    }

    private static void printPath(int j, int[] parent) {
        if (j == -1) return;
        printPath(parent[j], parent);
        System.out.print(j + " ");
    }
}

