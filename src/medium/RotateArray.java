package medium;

import java.util.*;

public class RotateArray {
    public  static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter size of array : ");
        int size=in.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=in.nextInt();
        }
        for(int i=0;i<size/2;i++){
            int temp=arr[i];
            arr[i]=arr[size-1-i];
            arr[size-1-i]=temp;
        }
        System.out.print(Arrays.toString(arr));
    }
}
