package day4;
import java.util.*;
public class LongestSubarray {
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
        int start=0;
        int sum=0;
        for(int end=0;end<size;end++){
            sum=sum+arr[end];
            while(sum>target && start<=end){
                sum=sum-arr[start];
                start++;
            }

        }
    }
}
