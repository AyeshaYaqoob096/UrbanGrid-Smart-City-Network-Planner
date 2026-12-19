import java.util.*;
import java.io.*;

public class Graph {
    ArrayList<Location> locations = new ArrayList<Location>();
    ArrayList<Edge> edges = new ArrayList<Edge>();
    HashTable directory = new HashTable(31);

    public void load(String filename) throws Exception {
        locations.clear();
        edges.clear();
        directory = new HashTable(31);

        Scanner file = new Scanner(new File(filename));
        int n = file.nextInt();
        int m = file.nextInt();

        for (int i = 0; i < n; i++) {
            String name = file.next();
            String type = file.next();
            Location location = new Location(name, type);
            locations.add(location);
            directory.insert(location);
        }

        for (int i = 0; i < m; i++) {
            String a = file.next();
            String b = file.next();
            double w = file.nextDouble();
            int u = indexOf(a);
            int v = indexOf(b);
            if (u != -1 && v != -1 && w > 0) {
                addRoad(u, v, w);
            }
        }
        file.close();
    }

    public int indexOf(String name) {
        for (int i = 0; i < locations.size(); i++) {
            if (locations.get(i).name.equalsIgnoreCase(name)) return i;
        }
        return -1;
    }

    public void addLocation(String name, String type) {
        if (name == null || name.trim().isEmpty() || indexOf(name) != -1) {
            System.out.println("Invalid name or location already exists!");
            return;
        }
        Location location = new Location(name.trim(), type.trim().toUpperCase());
        locations.add(location);
        directory.insert(location);
        System.out.println("Location added successfully.");
    }

    public boolean deleteLocation(String name) {
        int x = indexOf(name);
        if (x == -1) return false;

        locations.remove(x);
        directory.delete(name);

        ArrayList<Edge> updated = new ArrayList<Edge>();
        for (Edge e : edges) {
            if (e.source == x || e.destination == x) continue;
            int u = e.source > x ? e.source - 1 : e.source;
            int v = e.destination > x ? e.destination - 1 : e.destination;
            updated.add(new Edge(u, v, e.weight));
        }
        edges = updated;
        return true;
    }

    public void addRoad(int u, int v, double w) {
        if (u < 0 || v < 0 || u >= locations.size() || v >= locations.size()
                || u == v || w <= 0) {
            System.out.println("Invalid road!");
            return;
        }
        for (Edge e : edges) {
            if ((e.source == u && e.destination == v) ||
                (e.source == v && e.destination == u)) {
                e.weight = w;
                return;
            }
        }
        edges.add(new Edge(u, v, w));
    }

    public boolean removeRoad(int u, int v) {
        for (int i = 0; i < edges.size(); i++) {
            Edge e = edges.get(i);
            if ((e.source == u && e.destination == v) ||
                (e.source == v && e.destination == u)) {
                edges.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<ArrayList<Integer>> adjacencyList() {
        ArrayList<ArrayList<Integer>> list = new ArrayList<ArrayList<Integer>>();
        for (int i = 0; i < locations.size(); i++) {
            list.add(new ArrayList<Integer>());
        }
        for (Edge e : edges) {
            list.get(e.source).add(e.destination);
            list.get(e.destination).add(e.source);
        }
        return list;
    }

    public double[][] adjacencyMatrix() {
        int n = locations.size();
        double[][] matrix = new double[n][n];
        for (Edge e : edges) {
            matrix[e.source][e.destination] = e.weight;
            matrix[e.destination][e.source] = e.weight;
        }
        return matrix;
    }

    public void displayList() {
        ArrayList<ArrayList<Integer>> list = adjacencyList();
        System.out.println("\nADJACENCY LIST");
        for (int i = 0; i < locations.size(); i++) {
            System.out.print(locations.get(i).name + " -> ");
            for (int v : list.get(i)) {
                System.out.print(locations.get(v).name + " ");
            }
            System.out.println();
        }
    }

    public void displayMatrix() {
        double[][] matrix = adjacencyMatrix();
        System.out.println("\nADJACENCY MATRIX (0 = no direct road)");
        System.out.printf("%-16s", "");
        for (Location l : locations) System.out.printf("%-14s", l.name);
        System.out.println();
        for (int i = 0; i < matrix.length; i++) {
            System.out.printf("%-16s", locations.get(i).name);
            for (int j = 0; j < matrix.length; j++) {
                System.out.printf("%-14.1f", matrix[i][j]);
            }
            System.out.println();
        }
    }

    public void statistics() {
        int[] degree = new int[locations.size()];
        for (Edge e : edges) {
            degree[e.source]++;
            degree[e.destination]++;
        }
        System.out.println("Total Locations: " + locations.size());
        System.out.println("Total Roads: " + edges.size());
        if (locations.size() > 0) {
            int best = 0;
            for (int i = 1; i < degree.length; i++) {
                if (degree[i] > degree[best]) best = i;
            }
            System.out.println("Busiest Junction: " + locations.get(best).name);
            System.out.println("Connected Roads: " + degree[best]);
        }
    }
}
