package foundational;

import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            System.out.println("Enter size of array:");
            int size=in.nextInt();
            int[] arr=new int[size];
            System.out.println("Enter the array:");
            for(int i=0;i<arr.length;i++){
                arr[i]=in.nextInt();
            }
            int sum=0;
        for(int j=0;j<arr.length;j++){
            sum=sum+arr[j];
        }
        System.out.println("The sum is "+sum);

        }
    }

