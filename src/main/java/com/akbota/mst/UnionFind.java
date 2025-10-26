package com.akbota.mst;

import com.akbota.util.Stats;

public class UnionFind {
    private final int[] parent;
    private final int[] rank;
    private final Stats stats;

    public UnionFind(int n, Stats stats) {
        parent = new int[n];
        rank = new int[n];
        this.stats = stats;
        for (int i = 0; i < n; i++) parent[i] = i;
    }

    public int find(int x) {
        stats.finds++;
        if (parent[x] != x) parent[x] = find(parent[x]);
        return parent[x];
    }

    public boolean union(int x, int y) {
        stats.unions++;
        int rx = find(x);
        int ry = find(y);
        if (rx == ry) return false;
        if (rank[rx] < rank[ry]) parent[rx] = ry;
        else if (rank[ry] < rank[rx]) parent[ry] = rx;
        else {
            parent[ry] = rx;
            rank[rx]++;
        }
        return true;
    }
}
