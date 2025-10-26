package com.example.mst;

import com.example.mst.algo.KruskalMST;
import com.example.mst.algo.PrimMST;
import com.example.mst.model.Graph;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MSTCorrectnessTest {

    @Test
    void primAndKruskalSameCost() {
        Graph g = new Graph();
        g.addEdge("A","B",1);
        g.addEdge("B","C",2);
        g.addEdge("A","C",3);

        var prim = new PrimMST().compute(g);
        var kruskal = new KruskalMST().compute(g);

        assertEquals(prim.totalCost, kruskal.totalCost, 1e-9);
        assertEquals(g.V() - 1, prim.mstEdges.size());
        assertEquals(g.V() - 1, kruskal.mstEdges.size());
    }

    @Test
    void disconnectedGraphThrows() {
        Graph g = new Graph();
        g.addNode("A");
        g.addNode("B");
        assertThrows(IllegalStateException.class, () -> new PrimMST().compute(g));
        assertThrows(IllegalStateException.class, () -> new KruskalMST().compute(g));
    }
}
