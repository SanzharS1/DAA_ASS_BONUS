package com.example;

import java.util.*;

public class Graph {
    private int vertices;
    private List<Edge> edges;

    public Graph(int vertices) {
        this.vertices = vertices;
        this.edges = new ArrayList<>();
    }

    public void addEdge(int source, int destination, int weight) {
        edges.add(new Edge(source, destination, weight));
    }

    public int getVertices() {
        return vertices;
    }

    public List<Edge> getEdges() {
        return edges;
    }

    public List<Edge> buildMST() {
        List<Edge> mstEdges = new ArrayList<>();
        
        // Sort edges by weight
        List<Edge> sortedEdges = new ArrayList<>(edges);
        Collections.sort(sortedEdges);

        UnionFind uf = new UnionFind(vertices);

        for (Edge edge : sortedEdges) {
            int source = edge.getSource();
            int destination = edge.getDestination();

            // If including this edge doesn't form a cycle
            if (uf.union(source, destination)) {
                mstEdges.add(edge);
                
                // MST should have exactly V-1 edges
                if (mstEdges.size() == vertices - 1) {
                    break;
                }
            }
        }

        return mstEdges;
    }


    public Map<Integer, Set<Integer>> findComponents(List<Edge> mstEdges) {
        UnionFind uf = new UnionFind(vertices);

        // Build components using remaining edges
        for (Edge edge : mstEdges) {
            uf.union(edge.getSource(), edge.getDestination());
        }

        // Group vertices by their root
        Map<Integer, Set<Integer>> components = new HashMap<>();
        for (int i = 0; i < vertices; i++) {
            int root = uf.find(i);
            components.computeIfAbsent(root, k -> new HashSet<>()).add(i);
        }

        return components;
    }

    public Edge findReplacementEdge(Set<Integer> component1, Set<Integer> component2, Edge removedEdge) {
        Edge replacementEdge = null;
        int minWeight = Integer.MAX_VALUE;

        for (Edge edge : edges) {
            // Skip the removed edge
            if (edge.equals(removedEdge)) {
                continue;
            }
            
            int source = edge.getSource();
            int destination = edge.getDestination();

            // Check if this edge connects the two components
            boolean connects = (component1.contains(source) && component2.contains(destination)) ||
                             (component1.contains(destination) && component2.contains(source));

            if (connects && edge.getWeight() < minWeight) {
                minWeight = edge.getWeight();
                replacementEdge = edge;
            }
        }

        return replacementEdge;
    }

    public int calculateMSTWeight(List<Edge> mstEdges) {
        int totalWeight = 0;
        for (Edge edge : mstEdges) {
            totalWeight += edge.getWeight();
        }
        return totalWeight;
    }
}
