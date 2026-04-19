package day6;

import java.util.Scanner;

public class LessMoves {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter size of array : ");
        int size = in.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter array : ");
        for (int i = 0; i < size; i++) {
            arr[i] = in.nextInt();
        }
        for(int i=0;i<size-1;i++){
            for(int j=i+1;j<size;j++){
                if(arr[i]<arr[j]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        int median = arr[size/2];
        int moves=0;
        for(int i=0;i<size;i++){
            if((arr[i]-median)>=0){
                moves+=(arr[i]-median);
            }else if((arr[i]-median)<0){
                moves+=(arr[i]-median)*(-1);
            }
        }
        System.out.println("Total number of moves made are "+moves);
    }
}
