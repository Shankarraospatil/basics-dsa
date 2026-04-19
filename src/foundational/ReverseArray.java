package foundational;

import java.util.Scanner;
import java.util.Arrays;

public class ReverseArray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter size of array:");
        int size=in.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter the array:");
        for(int i=0;i<arr.length;i++){
            arr[i]=in.nextInt();
        }
        for(int i=0;i<(size/2);i++){
            int temp=arr[i];
            arr[i]=arr[size-1-i];
            arr[size-1-i]=temp;
        }
        System.out.println("Reversed array is " + Arrays.toString(arr));

    }
}
