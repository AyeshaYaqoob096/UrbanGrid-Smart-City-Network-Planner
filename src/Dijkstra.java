import java.util.*;

public class Dijkstra {
    static class Result {
        double[] distance;
        int[] previous;

        Result(double[] distance, int[] previous) {
            this.distance = distance;
            this.previous = previous;
        }
    }

    public static Result run(Graph g, int start) {
        int n = g.locations.size();
        double[] dist = new double[n];
        int[] prev = new int[n];
        boolean[] visited = new boolean[n];
        double[][] matrix = g.adjacencyMatrix();

        Arrays.fill(dist, Double.POSITIVE_INFINITY);
        Arrays.fill(prev, -1);
        dist[start] = 0;

        for (int i = 0; i < n; i++) {
            int u = -1;
            for (int j = 0; j < n; j++) {
                if (!visited[j] && (u == -1 || dist[j] < dist[u])) u = j;
            }
            if (u == -1 || Double.isInfinite(dist[u])) break;
            visited[u] = true;

            for (int v = 0; v < n; v++) {
                if (matrix[u][v] > 0 && !visited[v] &&
                    dist[u] + matrix[u][v] < dist[v]) {
                    dist[v] = dist[u] + matrix[u][v];
                    prev[v] = u;
                }
            }
        }
        return new Result(dist, prev);
    }

    public static void emergency(Graph g, int start) {
        Result r = run(g, start);
        int hospital = -1;

        for (int i = 0; i < g.locations.size(); i++) {
            if (g.locations.get(i).type.equalsIgnoreCase("H") &&
                !Double.isInfinite(r.distance[i]) &&
                (hospital == -1 || r.distance[i] < r.distance[hospital])) {
                hospital = i;
            }
        }

        if (hospital == -1) {
            System.out.println("No reachable hospital found!");
            return;
        }

        ArrayList<Integer> path = new ArrayList<Integer>();
        for (int x = hospital; x != -1; x = r.previous[x]) path.add(x);
        Collections.reverse(path);

        System.out.print("Nearest Hospital Route: ");
        printPath(g, path);
        System.out.println("Distance: " + r.distance[hospital] + " km");
        System.out.println("Hospital: " + g.locations.get(hospital).name);
    }

    static void printPath(Graph g, ArrayList<Integer> path) {
        for (int i = 0; i < path.size(); i++) {
            System.out.print(g.locations.get(path.get(i)).name);
            if (i < path.size() - 1) System.out.print(" -> ");
        }
        System.out.println();
    }
}
