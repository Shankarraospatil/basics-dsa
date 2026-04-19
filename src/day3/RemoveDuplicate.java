package day3;
import java.util.*;
public class RemoveDuplicate {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter size of array ");
        int size=in.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter array ");
        for(int i=0;i<size;i++){
            arr[i]=in.nextInt();
        }

        HashSet<Integer> set=new HashSet<>();
        for(int  i=0;i<size;i++){
            if(set.add(arr[i])){
                System.out.print(arr[i]+" ");
            }
        }

    }
}
/* Here in this  program we are not only finding the duplicate element but we also want an result which will not have duplicate values hence
   we are making use of the HashSet so  that in set it keeps only the unique values
 */