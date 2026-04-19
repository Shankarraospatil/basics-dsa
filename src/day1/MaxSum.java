package day1;
import java.util.*;
public class MaxSum {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter size of array ");
        int size=in.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter array ");
        for(int i=0;i<size;i++){
            arr[i]=in.nextInt();
        }

        int max=Integer.MIN_VALUE;
        for(int i=0;i<size;i++){
            int sum=0;
            for(int j=i;j<size;j++){
                sum=sum+arr[j];
                if(sum>max) {
                    max=sum;



                }


            }



        }
        System.out.println(max);

    }
}
