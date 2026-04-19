package medium;

import java.util.*;

public class DuplicateRemoval {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter size of array : ");
        int size = in.nextInt();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = in.nextInt();
        }
        int index=0;
        for(int i=1;i<size;i++){
            if(arr[index]!=arr[i]){
                index++;
                arr[index]=arr[i];
            }
        }
        for(int i=0;i<index;i++){
            System.out.print(arr[i]+" ");
        }

    }

}
