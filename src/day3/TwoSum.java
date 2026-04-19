package day3;
import java.util.*;
public class TwoSum {
    public static void main(String[]  args){
        Scanner in =  new Scanner(System.in);
        System.out.println("Enter size of array ");
        int size = in.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter array ");
        for(int i=0;i<size;i++){
            arr[i]=in.nextInt();
        }
        System.out.println("Enter sum ");
        int sum=in.nextInt();
        HashMap<Integer,Integer> map  = new HashMap<>();
        for(int i=0;i<size;i++){
            int rem=sum-arr[i];
            if(map.containsKey(rem)){
                System.out.println("Pair found "+rem+" "+arr[i]);
                return;
            }
            map.put(arr[i],1);//Instead of 1 we can also store i , here the count of value of the key is not important orr required , we are  only concerned with the key
        }
        System.out.println("No pair found");
    }
}


