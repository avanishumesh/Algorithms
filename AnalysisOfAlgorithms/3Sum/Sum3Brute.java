import java.util.Scanner;

public class Sum3Brute {

    public static int count(int[] a) {
        int n = a.length;
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k < n; k++) {
                    if (a[i] + a[j] + a[k] == 0) {
                        count++;
                    }
                }
            }
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Size of array");

        int n = scan.nextInt();
        int[] a = new int[n];
        System.out.println("Enter Numbers");
        for (int i = 0; i < n; i++) {
            a[i] = scan.nextInt();
        }
        System.out.println(count(a));

        scan.close();
    }
}
