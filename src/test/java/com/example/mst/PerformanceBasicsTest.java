package com.example.mst;

import com.example.mst.algo.KruskalMST;
import com.example.mst.algo.PrimMST;
import com.example.mst.model.Graph;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PerformanceBasicsTest {

    @Test
    void nonNegativeOperations() {
        Graph g = new Graph();
        g.addEdge("A","B",1);
        g.addEdge("B","C",2);
        g.addEdge("A","C",3);

        var prim = new PrimMST().compute(g);
        var kruskal = new KruskalMST().compute(g);

        assertTrue(prim.operations >= 0);
        assertTrue(kruskal.operations >= 0);
    }
}
