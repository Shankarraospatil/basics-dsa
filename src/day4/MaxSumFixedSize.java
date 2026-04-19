package day4;
import java.util.*;
public class MaxSumFixedSize {
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        System.out.println("Enter size  of array ");
        int size=in.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter array ");
        for(int i=0;i<size;i++){
            arr[i]=in.nextInt();
        }
        System.out.println("Enter window size ");
        int window=in.nextInt();
//        int windowsum=0;
        for(int i=0;i<window;i++){
//            windowsum=windowsum+arr[i];
            System.out.print(arr[i]+" ");
        }

        System.out.println();

//        int max=windowsum;
        for(int i=window;i<size;i++){
//            windowsum=windowsum+arr[i]-arr[i-window];
//            if(windowsum>max) {
//                max = windowsum;
//            }
            for(int j=i-window+1;j<=i;j++){
                System.out.print(arr[j]+" ");
            }
            System.out.println();
        }
//        System.out.println("Maximum sum is "+max);

    }
}
