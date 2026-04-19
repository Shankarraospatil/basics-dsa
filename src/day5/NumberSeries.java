//package day5;
//import java.util.*;
//public class NumberSeries {
//    public static void  main(String[] args){
//        Scanner in = new Scanner(System.in);
//        System.out.print("Enter n: ");
//        int n=in.nextInt();
//        int start=2;
//        int diff=2;
//        for(int i=1;i<n;i++){
//            start=start+diff;
//            diff+=2;
//        }
//        System.out.println(start);
//    }
//}

package day5;
import java.util.*;
public class NumberSeries {
    public static void  main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n=in.nextInt();
        int[] arr=new int[n];
        arr[0]=2;
        for(int i=1;i<n;i++){
            arr[i]=arr[i-1]+(i*2);
        }
        System.out.println(Arrays.toString(arr));
    }
}
