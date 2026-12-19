import java.util.Scanner;

public class Main {
    static Graph g = new Graph();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            g.load("data/city.txt");
            System.out.println("UrbanGrid city data loaded successfully.");
        } catch (Exception e) {
            System.out.println("Error loading city.txt: " + e.getMessage());
            System.out.println("Place city.txt inside the project's data folder.");
            return;
        }

        int choice;
        do {
            System.out.println("\n========== URBANGRID: SMART CITY NETWORK PLANNER ==========");
            System.out.println("1. Location Directory");
            System.out.println("2. City Map");
            System.out.println("3. Network Check (BFS and DFS)");
            System.out.println("4. Fibre Network Planner (Prim and Kruskal)");
            System.out.println("5. Emergency Dispatch (Dijkstra)");
            System.out.println("6. Fire Station Planner (Floyd-Warshall)");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = readInt();

            switch (choice) {
                case 1: locationDirectory(); break;
                case 2:
                    g.displayList();
                    g.displayMatrix();
                    g.statistics();
                    break;
                case 3: networkCheck(); break;
                case 4:
                    if (g.locations.isEmpty()) {
                        System.out.println("No locations available.");
                        break;
                    }
                    Prim.run(g, 0);
                    Kruskal.run(g);
                    break;
                case 5: emergencyDispatch(); break;
                case 6: fireStationPlanner(); break;
                case 0: System.out.println("Thank you for using UrbanGrid."); break;
                default: System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
    }

    static int readInt() {
        while (!input.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            input.next();
        }
        int value = input.nextInt();
        input.nextLine();
        return value;
    }

    static int askLocation() {
        System.out.print("Enter location name: ");
        String name = input.nextLine().trim();
        int index = g.indexOf(name);
        if (index == -1) System.out.println("Location not found!");
        return index;
    }

    static void locationDirectory() {
        int choice;
        do {
            g.directory.display();
            g.statistics();
            System.out.println("\nLOCATION DIRECTORY MENU");
            System.out.println("1. Add Location");
            System.out.println("2. Search Location");
            System.out.println("3. Delete Location");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter choice: ");
            choice = readInt();

            if (choice == 1) {
                System.out.print("Enter new location name (no spaces): ");
                String name = input.nextLine().trim();
                System.out.print("Enter type (H=Hospital, F=Fire Station, N=Normal): ");
                String type = input.nextLine().trim().toUpperCase();
                if (!type.equals("H") && !type.equals("F") && !type.equals("N")) {
                    System.out.println("Type must be H, F or N.");
                } else {
                    g.addLocation(name, type);
                }
            } else if (choice == 2) {
                System.out.print("Enter location name to search: ");
                String name = input.nextLine().trim();
                Location found = g.directory.search(name);
                if (found == null) System.out.println("Location not found!");
                else System.out.println("Found: " + found.name + " | Type: " + found.type);
            } else if (choice == 3) {
                System.out.print("Enter location name to delete: ");
                String name = input.nextLine().trim();
                if (g.deleteLocation(name)) System.out.println("Location deleted with its roads.");
                else System.out.println("Location not found!");
            } else if (choice != 0) {
                System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }

    static void networkCheck() {
        int start = askLocation();
        if (start == -1) return;
        BFS.run(g, start);
        DFS.run(g, start);
    }

    static void emergencyDispatch() {
        int start = askLocation();
        if (start == -1) return;
        System.out.println("\nEMERGENCY DISPATCH");
        Dijkstra.emergency(g, start);
    }

    static void fireStationPlanner() {
        int start = askLocation();
        if (start == -1) return;
        FloydWarshall.fireStationPlanner(g, start);
    }
}
