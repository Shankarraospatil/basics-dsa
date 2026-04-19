package medium;
import java.util.*;
public class FrequencyCount {
    public static void main(String[]  args){
        Scanner in=new Scanner(System.in);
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
        for(int key : map.keySet()){
//            System.out.println(key+" is present "+map.get(key)+" time");
            if(map.get(key)==1){
                System.out.print(key);
                return;
            }

        }
    }
}
