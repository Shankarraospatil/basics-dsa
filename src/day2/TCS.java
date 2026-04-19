package day2;
import java.util.*;
public class TCS {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter size ");
        int size=in.nextInt();
        int[] arr=new int[size*2];
        System.out.println("Enter pairs of numbers ");
        for(int i=0;i<size*2;i++){
            arr[i]=in.nextInt();
        }
        Map<Integer,Integer> map = new TreeMap<>();
        for(int i=0;i<size*2;i++){
            if(i%2 ==0){
                map.put(arr[i],arr[i+1]);
            }
        }
        for(int key : map.keySet()){
            int value=map.get(key);
            System.out.print(key+" "+value+" ");
        }

    }
}
