public class BitonicSearch {

    public boolean binarysearch(
        int[] a,
        int target,
        int hhigh,
        int llow,
        boolean ascending
    ) {
        int low = llow;
        int high = hhigh;
        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (a[mid] == target) {
                return true;
            }

            if (ascending) {
                if (a[mid] > target) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            } else {
                if (a[mid] > target) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }

        return false;
    }

    public int peakIndex(int[] a) {
        int low = 0;
        int high = a.length - 1;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (a[mid] < a[mid + 1]) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }

    public boolean bitonicS(int[] a, int target) {
        if (a.length == 0) {
            return false;
        }

        int peak = peakIndex(a);
        boolean a1 = binarysearch(a, target, peak, 0, true);
        boolean a2 = binarysearch(a, target, a.length - 1, peak, false);

        return a1 || a2;
    }
}
