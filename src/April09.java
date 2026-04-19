import java.util.*;

public class April09 {
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        System.out.print("Enter size of array : ");
        int size=in.nextInt();
        int[] arr=new int[size];
        System.out.print("Enter the array : ");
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
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        int max=0;
        for(int key : map.keySet()){
            int  value=map.get(key);
            if(value>max){
                max=value;
            }
        }
        System.out.println(max);

    }
}
