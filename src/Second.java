import java.util.Scanner;

public class Second {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter size of array : ");
        int size = in.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=in.nextInt();
        }
        int max=Integer.MIN_VALUE;
        for(int i=0;i<size;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        for(int i=0;i<size;i++){
            if(arr[i]==max){
                arr[i]=0;
            }
        }
        int second=arr[0];
        for(int i=1;i<size;i++){
            if(arr[i]>second){
                second=arr[i];
            }
        }
        System.out.print(second);

    }
}
