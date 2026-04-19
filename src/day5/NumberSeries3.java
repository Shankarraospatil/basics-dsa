package day5;
import java.util.*;
public class NumberSeries3 {
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        System.out.print("Enter n : ");
        int n=in.nextInt();
        int[] arr=new int[n];
        arr[0]=3;
        for(int i=1;i<n;i++) {
            if (i % 2 == 0) {
                arr[i] = arr[i - 2] * 2 + 1;
            } else {
                arr[i] = arr[i - 1] * 2;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
