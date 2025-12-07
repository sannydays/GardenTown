package model;

public class DisjointSet{
    private int[] parent;

    public DisjointSet(int size) {
        parent = new int[size];
        for (int i = 0; i < size; i++) {
            parent[i] = i; 
        }
    }

    // Mencari root dari elemen
    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // path compression
        }
        return parent[x];
    }

    // Menggabungkan dua grup
    public void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if (rootA != rootB) {
            parent[rootB] = rootA;
        }
    }

    // Mengecek apakah a dan b berada dalam grup yang sama
    public boolean connected(int a, int b) {
        return find(a) == find(b);
    }
}
