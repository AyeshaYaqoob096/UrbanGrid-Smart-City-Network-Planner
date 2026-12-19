import java.util.*;

public class Kruskal {
    public static void run(Graph g) {
        ArrayList<Edge> sorted = new ArrayList<Edge>(g.edges);
        sorted.sort(Comparator.comparingDouble(e -> e.weight));

        DisjointSet ds = new DisjointSet(g.locations.size());
        double total = 0;
        int count = 0;

        System.out.println("\nKRUSKAL ALGORITHM");
        for (Edge e : sorted) {
            if (ds.union(e.source, e.destination)) {
                System.out.println("Accepted: " +
                    g.locations.get(e.source).name + " - " +
                    g.locations.get(e.destination).name +
                    " (" + e.weight + " km)");
                total += e.weight;
                count++;
                if (count == g.locations.size() - 1) break;
            }
        }

        if (count == g.locations.size() - 1)
            System.out.println("Total Cable Length: " + total + " km");
        else
            System.out.println("City is disconnected. Complete MST is not possible.");
    }
}
