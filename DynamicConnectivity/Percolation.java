import edu.princeton.cs.algs4.WeightedQuickUnionUF;

/** Models an n-by-n percolation grid with initially blocked sites. */
public class Percolation {
    private final int n;
    private final boolean[] open;
    private final WeightedQuickUnionUF flow;
    private final WeightedQuickUnionUF fullness;
    private final int top;
    private final int bottom;
    private int openCount;

    /** Creates an initially blocked grid. */
    public Percolation(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Grid size must be positive");
        }
        this.n = n;
        open = new boolean[n * n];
        top = n * n;
        bottom = top + 1;
        flow = new WeightedQuickUnionUF(n * n + 2);
        // No virtual bottom here: prevents backwash in isFull().
        fullness = new WeightedQuickUnionUF(n * n + 1);
    }

    /** Opens a site and joins it to its open neighbours. */
    public void open(int row, int col) {
        validate(row, col);
        int site = index(row, col);
        if (open[site]) {
            return;
        }
        open[site] = true;
        openCount++;

        if (row == 1) {
            flow.union(site, top);
            fullness.union(site, top);
        }
        if (row == n) {
            flow.union(site, bottom);
        }
        connect(site, row - 1, col);
        connect(site, row + 1, col);
        connect(site, row, col - 1);
        connect(site, row, col + 1);
    }

    /** Returns whether the site is open. */
    public boolean isOpen(int row, int col) {
        validate(row, col);
        return open[index(row, col)];
    }

    /** Returns whether the site is open and connected to the top. */
    public boolean isFull(int row, int col) {
        validate(row, col);
        int site = index(row, col);
        return open[site] && fullness.find(site) == fullness.find(top);
    }

    /** Returns the number of distinct sites opened. */
    public int numberOfOpenSites() {
        return openCount;
    }

    /** Returns whether an open path connects the top to the bottom. */
    public boolean percolates() {
        return flow.find(top) == flow.find(bottom);
    }

    // Converts the public 1-based coordinates to a 0-based array index.
    private int index(int row, int col) {
        return (row - 1) * n + col - 1;
    }

    private void validate(int row, int col) {
        if (row < 1 || row > n || col < 1 || col > n) {
            throw new IllegalArgumentException("Row and column must be from 1 to n");
        }
    }

    // Connects an existing neighbour only if it is open.
    private void connect(int site, int row, int col) {
        if (row < 1 || row > n || col < 1 || col > n) {
            return;
        }
        int neighbour = index(row, col);
        if (open[neighbour]) {
            flow.union(site, neighbour);
            fullness.union(site, neighbour);
        }
    }
}
