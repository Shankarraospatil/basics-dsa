package day3;
import java.util.*;
public class FirstRepeating {
    public static void main(String[]  args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter size of  array ");
        int size=in.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter array ");
        for(int i=0;i<size;i++){
            arr[i]=in.nextInt();
        }
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<size;i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }else{
                map.put(arr[i],1);
            }
        }
        for(int i=0;i<size;i++){
            if(map.get(arr[i])>=2){
                System.out.println("First repeating element is "+arr[i]);
                return;
            }
        }
        System.out.println("There are no repeating elements");
    }
}


