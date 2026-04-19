package day1;
import java.util.*;

public class TwoSumHashmap {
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

        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0;i<size;i++){
            int rem=target-arr[i];
            if(map.containsKey(rem)){
                System.out.println("Pair found "+rem+" "+arr[i]);
                return;
            }
            map.put(arr[i],i);
        }
        System.out.println("No pair found");
    }
}
