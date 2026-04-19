package foundational;

import java.util.Scanner;

public class Sorted {

    public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            System.out.println("Enter size of array:");
            int size=in.nextInt();
            int[] arr=new int[size];
            System.out.println("Enter the array:");
            for(int i=0;i<arr.length;i++){
                arr[i]=in.nextInt();
            }
            boolean sorted=sort(arr);
        System.out.println(sorted);

        }
        public static boolean sort(int[] arr){
          for(int i=0;i<arr.length-1;i++){
              if(arr[i+1]<arr[i]){
                  return false;
              }
          }
          return true;
        }
}

