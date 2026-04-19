package youtube;
import java.util.*;
public class ReverseArray {
    public static  void  main(String[] args){
        Scanner in = new Scanner (System.in);
        System.out.print("Enter array : ");
        String str = in.nextLine().trim();
        String cleanStr = str.replace("[", "").replace("]", "").trim();
        String[] arr = cleanStr.split("[^-0-9]+");
        int[] array=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            if(!arr[i].isEmpty()){
            array[i]=Integer.parseInt(arr[i]);
            }
        }
        for(int i=0;i<(array.length)/2;i++){
            int temp=array[i];
            array[i]=array[array.length-1-i];
            array[array.length-1-i]=temp;
        }
        System.out.print(Arrays.toString(array));

    }
}
