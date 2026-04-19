package day6;
import java.util.*;
public class MaxProfit {
    public static void  main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter size of array : ");
        int size=in.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter array : ");
        for(int i=0;i<size;i++){
            arr[i]=in.nextInt();
        }
        int min_price=arr[0];
        int max_profit=0;
        for(int i=1;i<size;i++){
            if(arr[i]<min_price){
                min_price=arr[i];
            }else if(arr[i]-min_price>max_profit){
                max_profit=arr[i]-min_price;
            }
        }
        System.out.println("Max profit for given prices "+Arrays.toString(arr)+" is "+max_profit);
    }
}
