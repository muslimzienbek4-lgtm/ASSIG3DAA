package com.example.mst.algo;

import java.util.HashMap;
import java.util.Map;

public class DisjointSet<T> {
    private final Map<T, T> parent = new HashMap<>();
    private final Map<T, Integer> rank = new HashMap<>();

    public long makeSetOps = 0, findOps = 0, unionOps = 0;

    public void makeSet(T x) {
        parent.put(x, x);
        rank.put(x, 0);
        makeSetOps++;
    }

    public T find(T x) {
        findOps++;
        if (!parent.get(x).equals(x)) {
            parent.put(x, find(parent.get(x)));
        }
        return parent.get(x);
    }

    public boolean union(T a, T b) {
        unionOps++;
        T ra = find(a), rb = find(b);
        if (ra.equals(rb)) return false;

        int raRank = rank.get(ra);
        int rbRank = rank.get(rb);

        if (raRank < rbRank) parent.put(ra, rb);
        else if (raRank > rbRank) parent.put(rb, ra);
        else {
            parent.put(rb, ra);
            rank.put(ra, raRank + 1);
        }
        return true;
    }
}
