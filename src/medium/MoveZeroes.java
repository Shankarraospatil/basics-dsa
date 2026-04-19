package medium;
import java.util.*;
public class MoveZeroes {
    public static void  main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter size of array : ");
        int size=in.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=in.nextInt();
        }
        LinkedHashMap<Integer,Integer> map=new LinkedHashMap<>();
        for(int i=0;i<size;i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }else{
                map.put(arr[i],1);
            }
        }
        int num=map.get(0);
        for(int key : map.keySet()){
            if(key!=0) {
                System.out.print(key + " ");
            }
        }
        for(int i=1;i<=num;i++){
            System.out.print(0+" ");
        }
    }
}
