//Problem 2: Array Transformation Cost Minimization
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        // Check possibility
        for (int i = 1; i < n; i++) {
            if ((arr[i] - arr[0]) % k != 0) {
                System.out.println(-1);
                return;
            }
        }

        Arrays.sort(arr);

        int median = arr[n / 2];

        long operations = 0;

        for (int num : arr) {
            operations += Math.abs(num - median) / k;
        }

        System.out.println(operations);
    }
}
