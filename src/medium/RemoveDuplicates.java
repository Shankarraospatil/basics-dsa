package medium;
import java.util.*;
public class RemoveDuplicates {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter size of array : ");
        int size = in.nextInt();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = in.nextInt();
        }
        Set<Integer> set=new LinkedHashSet<>();
        for(int i=0;i<size;i++){
            set.add(arr[i]);
        }

        int index=0;
            for(int key : set){
                arr[index]=key;
                index++;
                if(index >= size-set.size()){
                    break;
                }
            }
            System.out.print(Arrays.toString(arr));
    }
}
