package day3;
import java.util.*;
public class DuplicateDetection {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter size of array ");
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
        boolean duplicate=false;
        for(int key : map.keySet()) {
            if (map.get(key) >= 2) {
                duplicate=true;
                System.out.println("Duplicates found " + key);
            }
        }
        if(!duplicate) {
            System.out.println("No duplicate values");
        }
    }
}
/* Here in this program we are only detecting which of the elements in the array are duplicate which is like ki which of the elements count in array
   is either two or more ,  hence inorder to make the count of elements in array we will have to  use HashMap
 */