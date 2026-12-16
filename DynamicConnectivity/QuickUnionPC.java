public class QuickUnionPC {

    private int[] id;

    public QuickUnionPC(int n) {
        id = new int[n];
        for (int i = 0; i < n; i++) {
            id[i] = id[id[i]]; // path halfs cuz it points to grandfather
            id[i] = i;
        }
    }

    public int root(int i) {
        while (i != id[i]) {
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

        id[i] = j;
    }
}
