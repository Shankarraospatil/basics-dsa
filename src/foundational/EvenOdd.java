package foundational;

import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter size of array:");
        int size = in.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter the array:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = in.nextInt();
        }
        int even = 0;
        int odd = 0;
        for (int j = 0; j < arr.length; j++) {
            if(arr[j]%2 == 0){
                even++;
            }else{
                odd++;
            }
        }
        System.out.println("Number of even numbers are "+even);
        System.out.println("Number of odd numbers are "+odd);
    }
}
