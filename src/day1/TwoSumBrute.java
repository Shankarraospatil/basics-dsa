package day1;
import java.util.*;

public class TwoSumBrute {
    public static  void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter size of array ");
        int size=in.nextInt();
        System.out.println("Enter target value ");
        int target=in.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter array ");
        for(int i=0;i<size;i++){
            arr[i]=in.nextInt();
        }

        for(int i=0;i<size;i++){
            int rem=target-arr[i];
            for(int j=i+1;j<size;j++){
                if(arr[j]==rem){
                    System.out.println(arr[i]+" "+arr[j]);
                    return;
                }
            }
        }
    }
}
