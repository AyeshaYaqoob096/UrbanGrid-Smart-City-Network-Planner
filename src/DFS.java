import java.util.*;

public class DFS {
    public static void run(Graph g, int start) {
        boolean[] visited = new boolean[g.locations.size()];
        System.out.print("DFS Traversal: ");
        visit(g, start, visited);
        System.out.println();
    }

    private static void visit(Graph g, int u, boolean[] visited) {
        visited[u] = true;
        System.out.print(g.locations.get(u).name + " ");
        for (int v : g.adjacencyList().get(u)) {
            if (!visited[v]) visit(g, v, visited);
        }
    }
}
