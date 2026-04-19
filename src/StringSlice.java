import java.util.Scanner;

public class StringSlice {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter string : ");
        String str=in.nextLine();
        String[] arr=str.split(" ");
//        for(int i=0;i<arr.length;i++){
//            char start=Character.toUpperCase(arr[i].charAt(0));
//            char end=Character.toLowerCase(arr[i].charAt(arr[i].length()-1));
//            String middle=arr[i].substring(1,arr[i].length()-1);
//            System.out.print(start+middle+end+" ");
//        }
        StringBuilder reverse=new StringBuilder();
        for(int i=0;i<arr.length;i++){
            StringBuilder string=new StringBuilder(arr[i]);
            string.reverse();
            reverse.append(string).append(" ");

        }
        System.out.print(reverse);
    }
}
