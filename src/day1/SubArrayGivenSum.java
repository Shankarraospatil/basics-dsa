package day1;

import java.util.Scanner;

public class SubArrayGivenSum {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter size of array ");
        int size=in.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter array ");
        for(int i=0;i<size;i++){
            arr[i]=in.nextInt();
        }
        System.out.println("Enter sum ");
        int target=in.nextInt();
        int sum=0;
        boolean found=false;
        for(int i=0;i<size;i++){
            for(int j=i;j<size;j++){
                sum=sum+arr[j];
                if(sum==target){
                    found=true;
                    for(int k=i;k<=j;k++){
                        System.out.print(arr[k]+" ");
                    }
                }
            }
            sum=0;

        }
        if(found==false){
            System.out.println("No sub array with given sum found");
        }

    }
}
