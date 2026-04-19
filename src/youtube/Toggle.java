package youtube;
import java.util.*;
public class Toggle {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter string : ");
        String str = in.nextLine();
        String[] parts = str.split(" ");
        StringBuilder answer  = new StringBuilder();
        for(int i=0;i<parts.length;i++){
            StringBuilder temp = new StringBuilder(parts[i]);
            answer.append(temp.reverse()).append(" ");
        }
        System.out.println(answer);
    }
}
