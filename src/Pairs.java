import java.util.Arrays;
import java.util.Scanner;

public class Pairs {
    public static void main(String[] args){
        Scanner in  = new Scanner(System.in);
        String arr=in.nextLine();
        String[] arr1=arr.split(" ");
        int[] arr2=new int[arr1.length];
        for(int i=0;i<arr1.length;i++){
            arr2[i]=Integer.parseInt(arr1[i]);
        }
        // We subtract 2 or 3 to ensure i+3 never hits the limit
        for (int i = 0; i < arr2.length - 2; i += 2) {
            for (int j = 0; j < arr2.length - 3; j += 2) {

                // Compare the "key" (even index)
                if (arr2[j] > arr2[j + 2]) {

                    // Swap the keys
                    int temp1 = arr2[j];
                    arr2[j] = arr2[j + 2];
                    arr2[j + 2] = temp1;

                    // Swap the "values" (odd index)
                    int temp2 = arr2[j + 1];
                    arr2[j + 1] = arr2[j + 3];
                    arr2[j + 3] = temp2;
                }
            }
        }
        for(int i=0;i<arr2.length-3;i++){
            if(i%2==0){
                if(arr2[i]==arr2[i+2]){
                    if(arr2[i+1]>arr2[i+3]){
                        int temp=arr2[i+1];
                        arr2[i+1]=arr2[i+3];
                        arr2[i+3]=temp;
                    }
                }

            }
        }
        System.out.println(Arrays.toString(arr2));
    }
}
