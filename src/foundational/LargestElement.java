package foundational;

import java.util.*;
public class LargestElement {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter size of array:");
        int size=in.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter the array:");
        for(int i=0;i<arr.length-1;i++){
            arr[i]=in.nextInt();
        }
        int largest=arr[0];
        for(int j=0;j<arr.length-1;j++){
            if(arr[j]>largest){
                largest=arr[j];
            }
        }
        System.out.println("Largest element is " + largest);

    }
}
