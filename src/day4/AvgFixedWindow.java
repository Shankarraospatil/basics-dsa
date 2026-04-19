/*
-Window is just fixe sized continuous array
-Ex: [5,4,3,6,9,7]
     window=3
     [5,4,3] [4,3,6] [3,6,9] [6,9,7] -- these are all the sub arrays of the above array with window size 3
     -So while finding the sum of sub arrays of given array , we first used to run the loops and get all the sub arrays
      but now what we will do is that , we will fix the window , get the sum of the  sub array beginning from the start
      and ending 1 behind the window and then after wards keep removing the previous array value from sum and keep adding
      the value after the window one by one (Basically its like moving the frame of fixed width)
      *Questions are - Find max sum of sub array of  fixed  window
                       Find number of subarrays with expected sum
                       Find average of all the subarrays with fixed window
-Windows logic works for the array with positive numbers and if its mix of positive and negative numbers then go for pre
fix sum and hashmaps methods.
     */

package day4;
import java.util.*;
public class AvgFixedWindow {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter size of array ");
        int size=in.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter array ");
        for(int i=0;i<size;i++){
            arr[i]=in.nextInt();
        }
        System.out.println("Enter window size ");
        int window=in.nextInt();
        int windowsum=0;
        for(int i=0;i<window;i++){
            windowsum=windowsum+arr[i];
        }
        double avg=(double)windowsum/window;
        System.out.printf("%.2f ",avg );
        for(int i=window;i<size;i++){
            windowsum=windowsum+arr[i]-arr[i-window];
            avg=(double)windowsum/window;
            System.out.printf("%.2f ",avg);
        }
    }
}
