package day1;

import java.util.Scanner;

public class SubArray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter size of array ");
        int size = in.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter array ");
        for (int i = 0; i < size; i++) {
            arr[i] = in.nextInt();
        }
        System.out.println("Enter the sum of sub array");

        int sum=0;
        int count=0;
        for(int i=0;i<size;i++){
            for(int j=i;j<size;j++){
                for(int k=i;k<=j;k++){
                    System.out.print(arr[k]+" ");
                    sum=sum+arr[k];
                }
                count++;
                System.out.println();
                System.out.println(sum);
                sum=0;
            }
        }
        System.out.println("No. of subarrays is  "+count);

    }
}
