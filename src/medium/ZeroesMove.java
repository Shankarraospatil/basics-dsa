package medium;
import java.util.*;
public class ZeroesMove {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter size of array : ");
        int size = in.nextInt();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = in.nextInt();
        }
        int zeroes=0;
        for(int i=0;i<size;i++){
            if(arr[i]==0){
                zeroes++;
            }
        }
        int[] result=new int[size];
        int index=0;
        for(int i=0;i<size;i++){
            if(arr[i]!=0){
                result[index]=arr[i];
                index++;
            }
        }
        for(int i=size-zeroes;i<size;i++){
            result[i]=0;
        }
        System.out.println(Arrays.toString(result));
    }
}