package day1;
import java.util.*;

public class SumStartEnd {

    public static void main(String[] args){
        Scanner in =new Scanner(System.in);
        System.out.println("Enter size of array ");
        int size=in.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter array ");
        for(int i=0;i<size;i++){
            arr[i]=in.nextInt();
        }
        int sum=0;
        System.out.println("Enter start index ");
        int start=in.nextInt();
        if(start<0){
            System.out.println("Start index cant be less than 0");
            return;
        }
        System.out.println("Enter end index ");
        int end=in.nextInt();
        if(end>=size){
            System.out.println("Start index cant be more than array  index size");
            return;
        }
        if(start > end){
            System.out.println("Start index can't be greater than end index");
            return;
        }
        for(int j=start;j<=end;j++){
            sum=sum+arr[j];
        }
        System.out.println("Sum is "+sum);
    }
}
