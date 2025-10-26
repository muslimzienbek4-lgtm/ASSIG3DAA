package com.example.mst.algo;

import com.example.mst.model.Edge;
import com.example.mst.model.Graph;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class KruskalMST {


    private static class CountingComparator implements Comparator<Edge> {
        long comparisons = 0;
        @Override
        public int compare(Edge e1, Edge e2) {
            comparisons++;
            return Double.compare(e1.weight, e2.weight);
        }
    }

    public static class Result {
        public final List<Edge> mstEdges;
        public final double totalCost;
        public final long comparisons; // сколько сравнений при сортировке
        public final long operations;  // makeSet + find + union + comparisons

        public Result(List<Edge> mstEdges, double totalCost, long comparisons, long operations) {
            this.mstEdges = mstEdges;
            this.totalCost = totalCost;
            this.comparisons = comparisons;
            this.operations = operations;
        }
    }

    public Result compute(Graph g) {
        // копия рёбер
        List<Edge> edges = new ArrayList<>(g.getEdges());

        // сортировка с подсчётом сравнений
        CountingComparator cmp = new CountingComparator();
        edges.sort(cmp);
        long comparisons = cmp.comparisons;

        // DSU
        DisjointSet<String> dsu = new DisjointSet<>();
        for (String v : g.getNodes()) dsu.makeSet(v);

        List<Edge> mst = new ArrayList<>();
        double cost = 0.0;

        for (Edge e : edges) {
            if (dsu.union(e.from, e.to)) {
                mst.add(e);
                cost += e.weight;
                if (mst.size() == g.V() - 1) break;
            }
        }

        if (mst.size() != g.V() - 1) {
            throw new IllegalStateException("Graph is disconnected: no MST");
        }

        long ops = dsu.makeSetOps + dsu.findOps + dsu.unionOps + comparisons;
        return new Result(mst, cost, comparisons, ops);
    }
}
