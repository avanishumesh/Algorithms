import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.StdRandom;
import edu.princeton.cs.algs4.StdStats;

/** Estimates the percolation threshold using independent random trials. */
public class PercolationStats {
    private static final double CONFIDENCE_95 = 1.96;
    private final double sampleMean;
    private final double sampleStddev;
    private final double margin;

    /** Performs trials experiments on an n-by-n grid. */
    public PercolationStats(int n, int trials) {
        if (n <= 0 || trials <= 0) {
            throw new IllegalArgumentException("Grid size and trials must be positive");
        }

        double[] thresholds = new double[trials];
        for (int t = 0; t < trials; t++) {
            Percolation grid = new Percolation(n);
            while (!grid.percolates()) {
                int row = StdRandom.uniformInt(n) + 1;
                int col = StdRandom.uniformInt(n) + 1;
                if (!grid.isOpen(row, col)) {
                    grid.open(row, col);
                }
            }
            thresholds[t] = grid.numberOfOpenSites() / ((double) n * n);
        }

        sampleMean = StdStats.mean(thresholds);
        sampleStddev = StdStats.stddev(thresholds);
        margin = CONFIDENCE_95 * sampleStddev / Math.sqrt(trials);
    }

    /** Returns the sample mean. */
    public double mean() {
        return sampleMean;
    }

    /** Returns the sample standard deviation (NaN for one trial). */
    public double stddev() {
        return sampleStddev;
    }

    /** Returns the lower endpoint of the 95% confidence interval. */
    public double confidenceLo() {
        return sampleMean - margin;
    }

    /** Returns the upper endpoint of the 95% confidence interval. */
    public double confidenceHi() {
        return sampleMean + margin;
    }

    /** Reads n and trials from the command line and prints the results. */
    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]);
        int trials = Integer.parseInt(args[1]);
        PercolationStats stats = new PercolationStats(n, trials);
        StdOut.printf("mean                    = %.16f%n", stats.mean());
        StdOut.printf("stddev                  = %.16f%n", stats.stddev());
        StdOut.printf("95%% confidence interval = [%.16f, %.16f]%n",
                      stats.confidenceLo(), stats.confidenceHi());
    }
}
