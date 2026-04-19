import java.util.*;
public class Sorting {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number of pairs : ");
        int n=in.nextInt();
        System.out.println("Enter the pairs : ");
        int[] arr=new int[n*2];
        for(int i=0;i<n*2;i++) {
            arr[i] = in.nextInt();
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n-1;j++){
                int indx1=j*2;
                int indx2=(j+1)*2;
                if(arr[indx1]>arr[indx2] || (arr[indx1]==arr[indx2] && arr[indx1+1]>arr[indx2+1])){
                    int temp1=arr[indx1];
                    arr[indx1]=arr[indx2];
                    arr[indx2]=temp1;

                    int temp2=arr[indx1+1];
                    arr[indx1+1]=arr[indx2+1];
                    arr[indx2+1]=temp2;
                }
            }

        }

        System.out.println(Arrays.toString(arr));
    }
}
