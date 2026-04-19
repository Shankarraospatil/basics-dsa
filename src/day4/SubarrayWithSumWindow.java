package day4;
import java.util.*;
public class SubarrayWithSumWindow {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter size of array ");
        int size=in.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter array ");
        for(int i=0;i<size;i++){
            arr[i]=in.nextInt();
        }
        System.out.println("Enter expected array sum");
        int sum=in.nextInt();
        int count=1;
        int windowsum=0;
        System.out.println("Enter window size ");
        int window=in.nextInt();
        for(int i=0;i<window;i++){
            windowsum=windowsum+arr[i];
            if(windowsum==sum){
                count++;
            }
        }
        for(int i=window;i<size;i++){
            windowsum=windowsum+arr[i]+arr[i-window];
            if(sum==windowsum){
                count++;
            }
        }
        System.out.println("Count of sub arrays with expected sum are "+count);
    }
}
