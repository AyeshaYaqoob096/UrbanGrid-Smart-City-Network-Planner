import java.util.*;

public class Prim {
    public static void run(Graph g, int start) {
        int n = g.locations.size();
        if (n == 0 || start < 0 || start >= n) return;

        boolean[] visited = new boolean[n];
        MinHeap heap = new MinHeap();
        ArrayList<ArrayList<Integer>> list = g.adjacencyList();
        double[][] matrix = g.adjacencyMatrix();

        heap.insert(new Edge(-1, start, 0));
        double total = 0;
        int count = 0;

        System.out.println("\nPRIM ALGORITHM");
        while (!heap.isEmpty()) {
            Edge e = heap.extractMin();
            int u = e.destination;
            if (visited[u]) continue;

            visited[u] = true;
            if (e.source != -1) {
                System.out.println("Selected: " +
                    g.locations.get(e.source).name + " - " +
                    g.locations.get(u).name + " (" + e.weight + " km)");
                total += e.weight;
                count++;
            }

            for (int v : list.get(u)) {
                if (!visited[v]) heap.insert(new Edge(u, v, matrix[u][v]));
            }
        }

        if (count == n - 1)
            System.out.println("Total Cable Length: " + total + " km");
        else
            System.out.println("City is disconnected. Complete MST is not possible.");
    }
}
