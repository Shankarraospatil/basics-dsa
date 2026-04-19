import java.util.*;
public class SortingMap {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number of pairs : ");
        int n=in.nextInt();
        System.out.println("Enter the pairs : ");
        int[] arr=new int[n*2];
        for(int i=0;i<n*2;i++) {
            arr[i] = in.nextInt();
        }
        Map<Integer,Integer> map=new TreeMap<>();
        for(int i=0;i<n*2;i=i+2){
            map.put(arr[i],arr[i+1]);
        }
        for(int key : map.keySet()){
            int value=map.get(key);
            System.out.print(key+" "+value+" ");
        }
    }
}
