public class QuickUnionWPC {

    private int id[];
    private int size[];

    public QuickUnionWPC(int n) {
        id = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            id[i] = i;
            size[i] = 1;
        }
    }

    public int root(int i) {
        while (i != id[i]) {
            id[i] = id[id[i]];
            i = id[i];
        }
        return i;
    }

    public boolean connected(int p, int q) {
        return root(p) == root(q);
    }

    public void union(int p, int q) {
        int i = root(p);
        int j = root(q);

        if (i == j) return;
        if (size[j] >= size[i]) {
            size[j] += size[i];
            id[i] = j;
        } else {
            size[i] += size[j];
            id[j] = i;
        }
    }
}
