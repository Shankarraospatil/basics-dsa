package day1;
import java.util.*;

public class SumStartEndPrefix {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter size of the array ");
        int size=in.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter array ");
        for(int i=0;i<size;i++){
            arr[i]=in.nextInt();
        }
        int[] prefix=new int[size];
        prefix[0]=arr[0];
        for(int j=1;j<size;j++){
            prefix[j]=prefix[j-1]+arr[j];
        }
        System.out.println("Enter start index ");
        int start=in.nextInt();
        System.out.println("Enter end index ");
        int end=in.nextInt();
        if(start<0 || end>=size || start>end){
            System.out.println("Invalid indices");
        }
        int sum=0;
        if(start==0){
           sum=prefix[end];
        }else{
            sum=prefix[end]-prefix[start-1];
        }
        System.out.println("Sum is "+sum);
    }
}
