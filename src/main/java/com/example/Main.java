package com.example;

public class Main {

    private static String repeatString(String str, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(str);
        }
        return sb.toString();
    }
    
    public static void main(String[] args) {
        // Create a sample graph with 6 vertices
        System.out.println("Initializing graph with sample data...\n");
        
        Graph graph = new Graph(6);
        
        // Add edges: (source, destination, weight)
        // This creates a connected graph
        graph.addEdge(0, 1, 4);
        graph.addEdge(0, 2, 3);
        graph.addEdge(1, 2, 1);
        graph.addEdge(1, 3, 2);
        graph.addEdge(2, 3, 4);
        graph.addEdge(2, 4, 3);
        graph.addEdge(3, 4, 3);
        graph.addEdge(3, 5, 6);
        graph.addEdge(4, 5, 2);
        
        System.out.println("Graph Created:");
        System.out.println("  Vertices: 6 (numbered 0-5)");
        System.out.println("  Edges: 9");
        System.out.println("\nEdge List:");
        for (Edge edge : graph.getEdges()) {
            System.out.printf("  %d -- %d (weight: %d)%n", 
                            edge.getSource(), edge.getDestination(), edge.getWeight());
        }
        
        // Run the demonstration
        // Parameter: index of edge to remove from MST (0-based)
        int edgeToRemove = 2; // Remove the 3rd edge from the MST
        
        MSTEdgeRemoval.runDemo(graph, edgeToRemove);
        
        System.out.println("\n" + repeatString("=", 60));
        System.out.println("DEMONSTRATION COMPLETED SUCCESSFULLY");
        System.out.println(repeatString("=", 60));
        System.out.println("\nTo modify the graph or test different scenarios:");
        System.out.println("  1. Edit the graph edges in Main.java");
        System.out.println("  2. Change the 'edgeToRemove' variable");
        System.out.println("  3. Recompile and run the program");
    }
}


