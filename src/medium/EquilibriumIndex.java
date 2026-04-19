package medium;
import java.util.*;
public class EquilibriumIndex {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter size of array : ");
        int size=in.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=in.nextInt();
        }
        int[] previous=new int[size];
        previous[0]=arr[0];
        for(int i=1;i<size;i++){
            previous[i]=previous[i-1]+arr[i];
        }
        System.out.println(Arrays.toString(previous));
        for(int i=1;i<size;i++) {

                if (previous[i - 1] == previous[size-1]-previous[i]){
                    System.out.print(i);
                }

        }
    }
}
