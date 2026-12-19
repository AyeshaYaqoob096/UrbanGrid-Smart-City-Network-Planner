import java.util.LinkedList;

public class HashTable {
    private LinkedList<Location>[] table;
    private int size;
    private int count;

    @SuppressWarnings("unchecked")
    public HashTable(int size) {
        this.size = size;
        table = new LinkedList[size];
        for (int i = 0; i < size; i++) {
            table[i] = new LinkedList<Location>();
        }
    }

    private int hash(String key) {
        return Math.abs(key.toLowerCase().hashCode()) % size;
    }

    public void insert(Location location) {
        int index = hash(location.name);
        for (Location item : table[index]) {
            if (item.name.equalsIgnoreCase(location.name)) {
                item.type = location.type;
                return;
            }
        }
        table[index].add(location); // Collision handling: chaining
        count++;
    }

    public Location search(String name) {
        int index = hash(name);
        for (Location item : table[index]) {
            if (item.name.equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
    }

    public boolean delete(String name) {
        int index = hash(name);
        for (int i = 0; i < table[index].size(); i++) {
            if (table[index].get(i).name.equalsIgnoreCase(name)) {
                table[index].remove(i);
                count--;
                return true;
            }
        }
        return false;
    }

    public void display() {
        System.out.println("\nLOCATION DIRECTORY (HASH TABLE)");
        System.out.printf("%-20s %-10s%n", "Location", "Type");
        System.out.println("--------------------------------");
        for (int i = 0; i < size; i++) {
            for (Location item : table[i]) {
                System.out.printf("%-20s %-10s%n", item.name, item.type);
            }
        }
        System.out.println("Total Locations: " + count);
        System.out.println("Collision Handling: Separate Chaining");
    }
}
