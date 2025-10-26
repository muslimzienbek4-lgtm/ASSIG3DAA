package com.example.mst.model;

import java.util.*;

public class Graph {
    private final Set<String> nodes = new LinkedHashSet<>();
    private final List<Edge> edges = new ArrayList<>();
    private final Map<String, List<Edge>> adj = new HashMap<>();

    public void addNode(String v) {
        nodes.add(v);
        adj.computeIfAbsent(v, k -> new ArrayList<>());
    }

    public void addEdge(String a, String b, double w) {
        if (!nodes.contains(a)) addNode(a);
        if (!nodes.contains(b)) addNode(b);
        Edge e = new Edge(a, b, w);
        edges.add(e);
        adj.get(a).add(e);
        adj.get(b).add(e); // граф неориентированный
    }

    public Set<String> getNodes() { return Collections.unmodifiableSet(nodes); }
    public List<Edge> getEdges() { return Collections.unmodifiableList(edges); }
    public List<Edge> adj(String v) { return Collections.unmodifiableList(adj.getOrDefault(v, List.of())); }

    public int V() { return nodes.size(); }
    public int E() { return edges.size(); }
}
