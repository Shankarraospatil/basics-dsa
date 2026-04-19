import java.util.Scanner;

public class Kadane {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter size of array : ");
        int size = in.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=in.nextInt();
        }
        for(int i=0;i<size;i++){
            for(int j=i;j<size;j++){
                int sum=0;
                for(int k=i;k<=j;k++){
                    System.out.print(arr[k]+" ");
                    sum=sum+arr[i];
                }
                System.out.println();
            }
        }



    }
}