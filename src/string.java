import java.util.Scanner;

public class string {
    static  int count(String s){
        int size=s.length()-1;
        int last=s.charAt(s.length()-1)-'0';
        if(size==last){
            return  1;
        }
        return 0;
    }
    public static  void main(String[] args){
        Scanner in = new Scanner(System.in);
        String str=in.nextLine();
        int  val=count(str);
        System.out.println(val);
    }
}
