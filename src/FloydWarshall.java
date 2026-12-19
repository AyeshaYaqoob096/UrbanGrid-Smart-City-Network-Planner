import java.util.*;

public class FloydWarshall {
    static class Result {
        double[][] distance;
        int[][] next;

        Result(double[][] distance, int[][] next) {
            this.distance = distance;
            this.next = next;
        }
    }

    public static Result run(Graph g) {
        int n = g.locations.size();
        double[][] dist = new double[n][n];
        int[][] next = new int[n][n];
        double[][] roads = g.adjacencyMatrix();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    dist[i][j] = 0;
                    next[i][j] = j;
                } else if (roads[i][j] > 0) {
                    dist[i][j] = roads[i][j];
                    next[i][j] = j;
                } else {
                    dist[i][j] = Double.POSITIVE_INFINITY;
                    next[i][j] = -1;
                }
            }
        }

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (!Double.isInfinite(dist[i][k]) &&
                        !Double.isInfinite(dist[k][j]) &&
                        dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                        next[i][j] = next[i][k];
                    }
                }
            }
        }
        return new Result(dist, next);
    }

    public static void fireStationPlanner(Graph g, int start) {
        Result r = run(g);
        int station = -1;

        for (int i = 0; i < g.locations.size(); i++) {
            if (g.locations.get(i).type.equalsIgnoreCase("F") &&
                !Double.isInfinite(r.distance[start][i]) &&
                (station == -1 || r.distance[start][i] < r.distance[start][station])) {
                station = i;
            }
        }

        System.out.println("\nFLOYD-WARSHALL SHORTEST DISTANCE TABLE");
        System.out.printf("%-16s", "");
        for (Location l : g.locations) System.out.printf("%-12s", l.name);
        System.out.println();

        for (int i = 0; i < g.locations.size(); i++) {
            System.out.printf("%-16s", g.locations.get(i).name);
            for (int j = 0; j < g.locations.size(); j++) {
                if (Double.isInfinite(r.distance[i][j]))
                    System.out.printf("%-12s", "INF");
                else
                    System.out.printf("%-12.1f", r.distance[i][j]);
            }
            System.out.println();
        }

        if (station == -1) {
            System.out.println("No reachable fire station found.");
            return;
        }

        System.out.println("\nNEAREST FIRE STATION ROUTE");
        System.out.print("Route: ");
        int current = start;
        System.out.print(g.locations.get(current).name);
        while (current != station) {
            current = r.next[current][station];
            if (current == -1) {
                System.out.println("\nRoute unavailable.");
                return;
            }
            System.out.print(" -> " + g.locations.get(current).name);
        }
        System.out.println();
        System.out.println("Distance: " + r.distance[start][station] + " km");
        System.out.println("Fire Station: " + g.locations.get(station).name);
    }
}
