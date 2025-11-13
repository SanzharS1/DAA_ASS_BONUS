package com.example;

import java.util.*;


public class MSTEdgeRemoval {

    private static String repeatString(String str, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(str);
        }
        return sb.toString();
    }

    public static void displayMST(List<Edge> mstEdges, String title) {
        System.out.println("\n" + repeatString("=", 60));
        System.out.println(title);
        System.out.println(repeatString("=", 60));
        
        int totalWeight = 0;
        for (int i = 0; i < mstEdges.size(); i++) {
            Edge edge = mstEdges.get(i);
            System.out.printf("%d. Edge: %d -- %d | Weight: %d%n", 
                            i + 1, edge.getSource(), edge.getDestination(), edge.getWeight());
            totalWeight += edge.getWeight();
        }
        
        System.out.println(repeatString("-", 60));
        System.out.printf("Total MST Weight: %d%n", totalWeight);
        System.out.println("Number of Edges: " + mstEdges.size());
        System.out.println(repeatString("=", 60));
    }

    public static void displayComponents(Map<Integer, Set<Integer>> components) {
        System.out.println("\n" + repeatString("=", 60));
        System.out.println("CONNECTED COMPONENTS AFTER EDGE REMOVAL");
        System.out.println(repeatString("=", 60));
        
        int componentNum = 1;
        for (Set<Integer> component : components.values()) {
            System.out.printf("Component %d: %s%n", componentNum++, component);
        }
        
        System.out.println(repeatString("=", 60));
    }

    public static void runDemo(Graph graph, int edgeIndexToRemove) {
        System.out.println("\n");
        System.out.println("╔" + repeatString("═", 58) + "╗");
        System.out.println("║" + centerText("MST EDGE REMOVAL AND REPLACEMENT DEMO", 58) + "║");
        System.out.println("╚" + repeatString("═", 58) + "╝");

        // Step 1: Build the MST
        System.out.println("\n[STEP 1] Building Minimum Spanning Tree using Kruskal's Algorithm...");
        List<Edge> originalMST = graph.buildMST();
        displayMST(originalMST, "ORIGINAL MINIMUM SPANNING TREE");

        // Step 2: Remove an edge
        System.out.println("\n[STEP 2] Removing edge from MST...");
        if (edgeIndexToRemove < 0 || edgeIndexToRemove >= originalMST.size()) {
            System.out.println("Invalid edge index! Using first edge instead.");
            edgeIndexToRemove = 0;
        }
        
        Edge removedEdge = originalMST.get(edgeIndexToRemove);
        System.out.println("\n" + repeatString("=", 60));
        System.out.println("EDGE REMOVED");
        System.out.println(repeatString("=", 60));
        System.out.printf("Removed Edge: %d -- %d | Weight: %d%n", 
                        removedEdge.getSource(), removedEdge.getDestination(), 
                        removedEdge.getWeight());
        System.out.println(repeatString("=", 60));

        // Create MST without the removed edge
        List<Edge> mstAfterRemoval = new ArrayList<>(originalMST);
        mstAfterRemoval.remove(edgeIndexToRemove);

        // Step 3: Find components
        System.out.println("\n[STEP 3] Analyzing connected components...");
        Map<Integer, Set<Integer>> components = graph.findComponents(mstAfterRemoval);
        displayComponents(components);

        // Step 4: Find replacement edge
        System.out.println("\n[STEP 4] Finding replacement edge to reconnect components...");
        
        if (components.size() != 2) {
            System.out.println("\nError: Expected exactly 2 components after removal!");
            return;
        }

        Iterator<Set<Integer>> iterator = components.values().iterator();
        Set<Integer> component1 = iterator.next();
        Set<Integer> component2 = iterator.next();

        Edge replacementEdge = graph.findReplacementEdge(component1, component2, removedEdge);

        if (replacementEdge != null) {
            System.out.println("\n" + repeatString("=", 60));
            System.out.println("REPLACEMENT EDGE FOUND");
            System.out.println(repeatString("=", 60));
            System.out.printf("New Edge: %d -- %d | Weight: %d%n", 
                            replacementEdge.getSource(), replacementEdge.getDestination(), 
                            replacementEdge.getWeight());
            System.out.println(repeatString("=", 60));

            // Step 5: Display new MST
            System.out.println("\n[STEP 5] Building new MST with replacement edge...");
            List<Edge> newMST = new ArrayList<>(mstAfterRemoval);
            newMST.add(replacementEdge);
            displayMST(newMST, "NEW MINIMUM SPANNING TREE");

            // Comparison
            int originalWeight = graph.calculateMSTWeight(originalMST);
            int newWeight = graph.calculateMSTWeight(newMST);
            
            System.out.println("\n" + repeatString("=", 60));
            System.out.println("COMPARISON");
            System.out.println(repeatString("=", 60));
            System.out.printf("Original MST Weight: %d%n", originalWeight);
            System.out.printf("New MST Weight: %d%n", newWeight);
            System.out.printf("Weight Difference: %d%n", newWeight - originalWeight);
            System.out.println(repeatString("=", 60));
        } else {
            System.out.println("\nNo replacement edge found! Graph may be disconnected.");
        }
    }

    private static String centerText(String text, int width) {
        int padding = (width - text.length()) / 2;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < padding; i++) {
            sb.append(" ");
        }
        sb.append(text);
        while (sb.length() < width) {
            sb.append(" ");
        }
        return sb.toString();
    }
}
