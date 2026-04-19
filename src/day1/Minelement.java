package day1;
import java.util.*;

public class Minelement {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter size of array");
        int size=in.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter the array");
        for(int i=0;i<size;i++){
            arr[i]=in.nextInt();
        }
        int min=arr[0];
        for(int j=0;j<size;j++){
            if(arr[j]<min){
                min=arr[j];
            }
        }
        System.out.println("Minimum element in array is " + min);
    }
}
