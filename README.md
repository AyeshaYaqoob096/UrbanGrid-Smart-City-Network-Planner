# UrbanGrid – Smart City Network Planner

**Course:** Data Structures Lab (CS 216L)  
**Language:** Java  
**IDE:** Eclipse

## Project Description

UrbanGrid is a console-based Smart City Network Planner developed in Java. It represents a city using a weighted undirected graph where locations are connected through roads with distances in kilometers.

The system manages city locations, checks network connectivity, plans minimum-cost fibre networks, finds emergency routes, and calculates shortest distances between locations.

## Data Structures and Algorithms

- **Custom Hash Table:** Stores, inserts, searches, and deletes locations using separate chaining.
- **Graph:** Represents city roads using an adjacency list and adjacency matrix.
- **BFS:** Visits locations level by level.
- **DFS:** Explores connected locations.
- **Custom Min Heap:** Supports Prim's algorithm.
- **Disjoint Set (Union-Find):** Detects cycles in Kruskal's algorithm.
- **Prim's Algorithm:** Finds a Minimum Spanning Tree.
- **Kruskal's Algorithm:** Finds a Minimum Spanning Tree.
- **Dijkstra's Algorithm:** Finds the shortest route to the nearest hospital.
- **Floyd-Warshall Algorithm:** Calculates shortest distances between all pairs of locations.

## Dataset

The file `data/city.txt` contains:

- 15 city locations.
- 25 two-way weighted roads.
- Location types:
  - `H` = Hospital
  - `N` = Normal Location

### Input File Format

1. First line contains the number of locations and roads.
2. Next lines contain location names and their types.
3. Remaining lines contain two location names and road distance in kilometers.

## Project Modules

### 1. Location Directory
- Display all locations.
- Add a new location.
- Search for a location by name.
- Delete a location.
- Handle hash collisions using separate chaining.

### 2. City Map
- Display adjacency list.
- Display adjacency matrix.
- Show total locations and roads.
- Identify the busiest junction.

### 3. Network Check
- Perform BFS traversal.
- Perform DFS traversal.
- Check network connectivity.
- Identify connected components.

### 4. Fibre Network Planner
- Find minimum spanning tree using Prim's algorithm.
- Find minimum spanning tree using Kruskal's algorithm.
- Display selected roads and total cable length.

### 5. Emergency Dispatch
- Find the nearest hospital.
- Display the shortest emergency route.
- Recalculate the route after closing a road.

### 6. Fire Station Planner
- Calculate all-pairs shortest distances using Floyd-Warshall.
- Display the shortest distance between locations.
- Recommend a suitable central location based on shortest distances.

## How to Run in Eclipse

1. Open Eclipse IDE.
2. Import or create the Java project named `UrbanGrid`.
3. Copy all Java files into the `src` folder.
4. Create a folder named `data` in the project directory.
5. Place `city.txt` inside the `data` folder.
6. Open `Main.java`.
7. Select **Run As → Java Application**.
8. Use the console menu to access different modules.

## Main Menu

| Option | Module |
|---|---|
| 1 | Location Directory |
| 2 | City Map |
| 3 | Network Check (BFS and DFS) |
| 4 | Fibre Network Planner (Prim and Kruskal) |
| 5 | Emergency Dispatch (Dijkstra) |
| 6 | Fire Station Planner (Floyd-Warshall) |
| 0 | Exit |

## Time Complexity

| Component | Time Complexity |
|---|---|
| Hash Table Search | Average O(1), Worst O(n) |
| Hash Table Insertion | Average O(1), Worst O(n) |
| BFS | O(V + E) |
| DFS | O(V + E) |
| Kruskal | O(E log E) |
| Prim with Min Heap | Depends on heap implementation |
| Dijkstra | Depends on implementation |
| Floyd-Warshall | O(V³) |

## Graph Picture


## Output Screenshots

1. Location Directory
2. City Map
3. Network Check
4. Fibre Network Planner
5. Emergency Dispatch
6. Fire Station Planner

## Important Notes

- All roads are undirected and have positive distances.
- Road distances are measured in kilometers.
- A newly added location has no roads until connections are added.
- Deleting a location also removes its connected roads.

