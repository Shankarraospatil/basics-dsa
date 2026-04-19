package day4;
import java.util.*;

public class SubArraysCounLessSum {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int size = in.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter array elements: ");
        for (int i = 0; i < size; i++) {
            arr[i] = in.nextInt();
        }
        System.out.print("Enter target sum: ");
        int target = in.nextInt();
        int start = 0;
        long sum = 0;
        int count = 0;
        for (int end = 0; end < size; end++) {
            sum += arr[end];
            while (sum > target && start <= end) {
                sum -= arr[start];
                start++;
            }
            count += (end - start + 1);
        }
        System.out.println("Total subarrays with sum <= " + target + " is: " + count);
    }
}
