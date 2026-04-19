import java.util.Scanner;

public class CheckSorted {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter size of array ");
        int size=in.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter array ");
        for(int i=0;i<size;i++){
            arr[i]=in.nextInt();
        }
        for(int j=0;j<size-1;j++){
            if(arr[j+1]<arr[j]){
                System.out.println("Not sorted");
                return;
            }
        }
        System.out.println("Sorted");
    }
}
