import java.util.*;

public class BFS {
    public static void run(Graph g, int start) {
        ArrayList<ArrayList<Integer>> list = g.adjacencyList();
        boolean[] visited = new boolean[g.locations.size()];
        Queue<Integer> queue = new LinkedList<Integer>();

        visited[start] = true;
        queue.add(start);

        System.out.print("BFS Traversal: ");
        while (!queue.isEmpty()) {
            int u = queue.remove();
            System.out.print(g.locations.get(u).name + " ");
            for (int v : list.get(u)) {
                if (!visited[v]) {
                    visited[v] = true;
                    queue.add(v);
                }
            }
        }
        System.out.println();
    }
}
