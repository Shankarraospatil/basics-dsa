package medium;
import java.util.*;
public class SecondLargeSmallSorting {
    public  static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter size of array : ");
        int size=in.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=in.nextInt();
        }
        for(int i=0;i<size-1;i++){
            for(int j=i+1;j<size;j++){
                if(arr[i]>arr[j]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
        System.out.println("Second largest : "+seclargest(arr));
        System.out.print("Second smallest : "+secsmallest(arr));

        }
        static int seclargest(int[] arr){
            for(int i=arr.length-1;i>=0;i--){
                if(arr[i]!=arr[i-1]){
                    return arr[i-1];
                }
            }
            return 0;
        }
         static int secsmallest(int[] arr){
            for(int i=0;i<arr.length;i++){
            if(arr[i]!=arr[i+1]){
                return arr[i+1];
            }
        }
        return 0;
    }

}
