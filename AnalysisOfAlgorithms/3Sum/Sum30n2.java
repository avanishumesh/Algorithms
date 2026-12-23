import java.util.Arrays;
import java.util.Scanner;

public class Sum30n2 {

    public static int count(int[] a) {
        int count = 0;
        Arrays.sort(a);
        for (int i = 0; i < a.length - 2; i++) {
            int left = i + 1;
            int right = a.length - 1;

            while (left < right) {
                long sum = (long) a[i] + a[left] + a[right];

                if (sum == 0) {
                    count++;
                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter size of array");
        int n = scanner.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt();
        }

        System.out.println(count(a));
    }
}
