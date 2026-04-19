package foundational;

import java.util.*;
public class SecondLargest {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter size of array ");
        int size = in.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter the array ");
        for (int i = 0; i < size; i++) {
            arr[i] = in.nextInt();
        }
        for (int j = 0; j < size-1; j++) {
            for (int k = j + 1; k < size; k++) {
                if (arr[j] > arr[k]) {
                    int temp = arr[j];
                    arr[j] = arr[k];
                    arr[k] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
        int largest = arr[size - 1];
        int second=largest;
        boolean found=false;
        for (int l = 2; l < size+1 ; l++) {
            if (arr[size-l] != largest){
                second=arr[size-l];
                System.out.println("Second larget element is "+second);
                found=true;
                return;
            }
        }
        if(found == false){
            System.out.println("All are same numbers");
        }

    }
}
