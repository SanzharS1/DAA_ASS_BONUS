# MST Edge Removal and Replacement - Bonus Task

## Project Description

This project implements an efficient solution for the **MST Edge Removal Bonus Task**. It demonstrates:
- Building a Minimum Spanning Tree (MST) using Kruskal's algorithm
- Removing an edge from the MST
- Finding connected components after edge removal
- Efficiently finding a replacement edge to reconnect the components
- Displaying the new MST with the replacement edge

## Requirements Compliance

This project fully satisfies all teacher requirements:

✅ **Requirement 1**: Implemented in Java, runnable directly after cloning from GitHub  
✅ **Requirement 2**: Program builds MST, displays edges, removes edge, shows components, finds replacement  
✅ **Requirement 3**: Organized in GitHub repository, easy to compile and execute  
✅ **Requirement 4**: Clear instructions included in README.md (this file)

## How to Run the Program

### Prerequisites

- **Java JDK 8 or higher** must be installed
- Verify installation: `java -version` and `javac -version`

### Quick Start (3 Simple Steps)

#### Step 1: Clone the Repository
```bash
git clone https://github.com/YOUR_USERNAME/DAA_ASS_BONUS.git
cd DAA_ASS_BONUS
```

#### Step 2: Compile the Project
```bash
javac -encoding UTF-8 -d target/classes src/main/java/com/example/*.java
```

#### Step 3: Run the Program
```bash
java -cp target/classes com.example.Main
```

### Alternative: Using Your IDE

1. Open the project folder in IntelliJ IDEA, Eclipse, or VS Code
2. Locate `src/main/java/com/example/Main.java`
3. Right-click on `Main.java` and select **"Run Main.main()"**

### Alternative: Using Maven (if installed)

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.example.Main"
```

## Expected Output

The program will display:

1. **Graph Information** - Shows all vertices and edges
2. **Original MST** - Displays MST edges with total weight
3. **Edge Removal** - Shows which edge was removed
4. **Connected Components** - Lists vertices in each component after removal
5. **Replacement Edge** - Shows the optimal edge found to reconnect components
6. **New MST** - Displays updated MST with the replacement edge
7. **Comparison** - Shows weight difference between original and new MST

Example output:
```
[STEP 1] Building Minimum Spanning Tree using Kruskal's Algorithm...
Original MST Weight: 11

[STEP 2] Removing edge from MST...
Removed Edge: 4 -- 5 | Weight: 2

[STEP 3] Analyzing connected components...
Component 1: [0, 1, 2, 3, 4]
Component 2: [5]

[STEP 4] Finding replacement edge to reconnect components...
New Edge: 3 -- 5 | Weight: 6

[STEP 5] Building new MST with replacement edge...
New MST Weight: 15
Weight Difference: 4
```

## Project Structure

```
DAA_ASS_BONUS/
├── src/main/java/com/example/
│   ├── Main.java              # Entry point - run this file
│   ├── Edge.java              # Edge representation with weight
│   ├── Graph.java             # Graph operations and MST algorithms
│   ├── UnionFind.java         # Union-Find data structure
│   └── MSTEdgeRemoval.java    # Demonstration logic
├── pom.xml                    # Maven configuration
├── .gitignore                 # Git ignore rules
└── README.md                  # This file
```

## How to Modify the Graph

To test with different graphs, edit `Main.java`:

```java
// Change number of vertices
Graph graph = new Graph(10);

// Add custom edges (source, destination, weight)
graph.addEdge(0, 1, 5);
graph.addEdge(1, 2, 3);
// ... add more edges

// Change which edge to remove (0-based index in MST)
int edgeToRemove = 0; // Removes first edge in MST
```

After modifications, recompile and run:
```bash
javac -encoding UTF-8 -d target/classes src/main/java/com/example/*.java
java -cp target/classes com.example.Main
```

## Algorithm Details

### MST Construction (Kruskal's Algorithm)
- **Time Complexity**: O(E log E) where E is the number of edges
- **Uses**: Union-Find data structure with path compression and union by rank
- **Process**: 
  1. Sort all edges by weight
  2. Add edges one by one if they don't form a cycle
  3. Stop when V-1 edges are added (V = number of vertices)

### Edge Removal and Replacement
- **Edge Removal**: O(1) - direct removal from list
- **Component Finding**: O(V + E) - traverse remaining edges
- **Replacement Search**: O(E) - scan all edges to find minimum weight edge connecting the two components
- **Overall Complexity**: O(E log E) - dominated by MST construction

### Key Features
- ✅ Excludes the removed edge when searching for replacement
- ✅ Finds minimum weight edge that reconnects components
- ✅ Efficient Union-Find with optimizations (path compression, union by rank)
- ✅ Clear step-by-step visualization of the process

## Implementation Notes

### Classes Overview

**Main.java**
- Entry point of the program
- Creates sample graph with 6 vertices and 9 edges
- Configures which edge to remove
- Runs the demonstration

**Edge.java**
- Represents a weighted edge between two vertices
- Implements `Comparable` for sorting by weight
- Symmetric equality: edge (u,v) equals edge (v,u)

**Graph.java**
- Stores graph as list of edges
- Implements Kruskal's MST algorithm
- Finds connected components using Union-Find
- Searches for optimal replacement edge

**UnionFind.java**
- Efficient disjoint set data structure
- Path compression: makes subsequent finds faster
- Union by rank: keeps trees balanced
- Nearly O(1) operations

**MSTEdgeRemoval.java**
- Coordinates the demonstration
- Formats and displays output
- Shows all 5 steps clearly

## ✅ Teacher Requirements Checklist

| Requirement                      | Status | Implementation                                     |
|----------------------------------|--------|----------------------------------------------------| 
| Build MST from graph             | ✅      | Kruskal's algorithm in `Graph.buildMST()`          |
| Display MST edges before removal | ✅      | `MSTEdgeRemoval.displayMST()` shows all edges      |
| Remove one edge from MST         | ✅      | Removes specified edge by index                    |
| Show resulting components        | ✅      | `Graph.findComponents()` and display method        |
| Find replacement edge            | ✅      | `Graph.findReplacementEdge()` finds minimum weight |
| Display new MST                  | ✅      | Shows complete new MST with replacement            |
| Run after cloning                | ✅      | Simple compile and run commands                    |
| Easy compilation                 | ✅      | Single javac command compiles all files            |
| Clear README instructions        | ✅      | This file with step-by-step guide                  |

## Educational Value

This project demonstrates:
- **Greedy Algorithms**: Kruskal's MST selection strategy
- **Data Structures**: Union-Find with optimizations
- **Graph Theory**: Spanning trees, connected components
- **Algorithm Design**: Efficient edge replacement strategy
- **Software Engineering**: Clean code, modularity, documentation

## Additional Documentation

- **Javadoc Comments** - Inline documentation in all classes

## Troubleshooting

**Issue**: "javac is not recognized"
- **Solution**: Install Java JDK and add to system PATH

**Issue**: "Could not find or load main class"
- **Solution**: Make sure you're in the project root directory and compiled to `target/classes`

**Issue**: Compilation errors
- **Solution**: Verify Java 8+ is installed: `java -version`

## Author: Sabyrov Sanzhar



