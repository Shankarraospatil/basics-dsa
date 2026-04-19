package day1;
import java.util.*;

public class Secondlargest {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter size of array ");
        int size=in.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter array ");
        for(int i=0;i<size;i++){
            arr[i]=in.nextInt();
        }
        for(int j=0;j<size-1;j++){
            for(int k=j+1;k<size;k++){
                if(arr[j]>arr[k]){
                    int temp=arr[j];
                    arr[j]=arr[k];
                    arr[k]=temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
        boolean found=false;
        int largest=arr[size-1];
        for(int m =size-1;m>0;m--){
            if(arr[m-1]!=largest){
                found=true;
                System.out.println("Second larget element is "+arr[m-1]);
                return;
            }
        }
        if(found == false){
            System.out.println("All are same numbers");
        }
    }
}
