package day4;
import java.util.*;
public class SubarrayGivenSum {
    public static void main(String[] args){
        Scanner in =  new Scanner(System.in);
        System.out.println("Enter size of array ");
        int size=in.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter array ");
        for(int i=0;i<size;i++){
            arr[i]=in.nextInt();
        }
        System.out.println("Enter sum ");
        int target=in.nextInt();
        int start=0;
        int sum=0;
        for(int end=0;end<size;end++){
            sum=sum+arr[end];
            while(sum>target && start<=end){
                sum=sum-arr[start];
                start++;
            }
            if(sum==target){
                System.out.println("Found from "+start+" to  "+end);
                return;
            }
        }
    }
}
