import java.util.*;
public class VerbalKhoKho {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int num=in.nextInt();
        int[] arr=new int[num];
        for(int i=0;i<num;i++){
            arr[i]=in.nextInt();
        }
        int first=arr[0];
        int count=0;
        for(int i=1;i<num;i++){
            if(arr[i]!=first){
                count++;
            }
        }
        System.out.println(count);

    }
}
