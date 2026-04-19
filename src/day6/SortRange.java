package day6;
import java.util.*;
public class SortRange {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter size of array : ");
        int size=in.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter array : ");
        for(int i=0;i<size;i++){
            arr[i]=in.nextInt();
        }
        for(int i=0;i<size-1;i++){
            for(int j=i+1;j<size;j++){
                if(arr[i]>arr[j]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
        System.out.println("Maximum profit is "+ (arr[size-1]-arr[0]));
    }
}
